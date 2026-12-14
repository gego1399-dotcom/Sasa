package K6;

import C6.h;
import C6.i;
import C6.j;
import L6.m;
import L6.o;
import L6.u;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;

/* loaded from: classes3.dex */
public final class b implements ImageDecoder$OnHeaderDecodedListener {

    /* renamed from: a, reason: collision with root package name */
    public final u f9082a = u.a();

    /* renamed from: b, reason: collision with root package name */
    public final int f9083b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9084c;

    /* renamed from: d, reason: collision with root package name */
    public final C6.a f9085d;

    /* renamed from: e, reason: collision with root package name */
    public final m f9086e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f9087f;

    /* renamed from: g, reason: collision with root package name */
    public final j f9088g;

    public b(int i10, int i11, i iVar) {
        this.f9083b = i10;
        this.f9084c = i11;
        this.f9085d = (C6.a) iVar.c(o.f9764f);
        this.f9086e = (m) iVar.c(m.f9761g);
        h hVar = o.f9767i;
        this.f9087f = iVar.c(hVar) != null && ((Boolean) iVar.c(hVar)).booleanValue();
        this.f9088g = (j) iVar.c(o.f9765g);
    }

    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.f9082a.c(this.f9083b, this.f9084c, this.f9087f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f9085d == C6.a.f2621b) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int i10 = this.f9083b;
        if (i10 == Integer.MIN_VALUE) {
            i10 = size.getWidth();
        }
        int i11 = this.f9084c;
        if (i11 == Integer.MIN_VALUE) {
            i11 = size.getHeight();
        }
        float b7 = this.f9086e.b(size.getWidth(), size.getHeight(), i10, i11);
        int round = Math.round(size.getWidth() * b7);
        int round2 = Math.round(b7 * size.getHeight());
        if (Log.isLoggable("ImageDecoder", 2)) {
            size.getWidth();
            size.getHeight();
        }
        imageDecoder.setTargetSize(round, round2);
        j jVar = this.f9088g;
        if (jVar != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((jVar == j.f2632a && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
