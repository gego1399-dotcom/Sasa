package io.flutter.view;

import android.view.Surface;

/* loaded from: classes4.dex */
public interface TextureRegistry$SurfaceProducer extends o {
    Surface getForcedNewSurface();

    int getHeight();

    Surface getSurface();

    int getWidth();

    boolean handlesCropAndRotation();

    @Override // io.flutter.view.o
    /* synthetic */ long id();

    @Override // io.flutter.view.o
    /* synthetic */ void release();

    void scheduleFrame();

    void setCallback(n nVar);

    void setSize(int i10, int i11);
}
