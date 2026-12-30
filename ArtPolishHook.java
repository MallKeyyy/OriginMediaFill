package com.mallkey.originmediafill.hook;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.widget.ImageView;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/** Trims the black bars YouTube bakes into 4:3 thumbnails. Add to assets/xposed_init. */
public class ArtPolishHook extends XC_MethodHook implements IXposedHookLoadPackage {

    private static final int TAG_BG = 0x7f0a9011; // the module's own background ImageView

    public ArtPolishHook() {
        super(100); // higher priority: afterHookedMethod runs after HiResArtHook
    }

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        XposedHelpers.findAndHookMethod(ImageView.class, "setImageBitmap", Bitmap.class, this);
        XposedHelpers.findAndHookMethod(ImageView.class, "setImageDrawable", Drawable.class, this);
    }

    @Override
    protected void afterHookedMethod(MethodHookParam param) {
        ImageView view = (ImageView) param.thisObject;
        if (!Boolean.TRUE.equals(view.getTag(TAG_BG))) return;
        Drawable d = view.getDrawable();
        if (d instanceof BitmapDrawable) {
            Bitmap old = ((BitmapDrawable) d).getBitmap();
            Bitmap cut = trim(old);
            if (cut != old) view.setImageBitmap(cut);
        } else if (d instanceof LayerDrawable) { // crossfade in progress
            LayerDrawable layers = (LayerDrawable) d;
            int top = layers.getNumberOfLayers() - 1;
            if (top < 0) return;
            Drawable layer = layers.getDrawable(top);
            if (!(layer instanceof BitmapDrawable)) return;
            Bitmap old = ((BitmapDrawable) layer).getBitmap();
            Bitmap cut = trim(old);
            if (cut != old) layers.setDrawable(top, new BitmapDrawable(view.getResources(), cut));
        }
    }

    static Bitmap trim(Bitmap source) {
        if (source == null) return source;
        int w = source.getWidth(), h = source.getHeight();
        XposedBridge.log("OMF art " + w + "x" + h);
        if (h < 40 || Math.abs(w * 3 - h * 4) > w / 10) return source; // 4:3 only
        Bitmap b = source.copy(Bitmap.Config.ARGB_8888, false); // readable pixels
        if (b == null) return source;
        int bar = h / 8;
        for (int i = 1; i < 8; i++) {
            int x = w * i / 8;
            if ((b.getPixel(x, 1) & 0xE0E0E0) != 0) return source;
            if ((b.getPixel(x, bar - 3) & 0xE0E0E0) != 0) return source;
            if ((b.getPixel(x, h - 2) & 0xE0E0E0) != 0) return source;
            if ((b.getPixel(x, h - bar + 2) & 0xE0E0E0) != 0) return source;
        }
        int y = bar + 1;
        return Bitmap.createBitmap(b, 0, y, w, h - y * 2);
    }
}
