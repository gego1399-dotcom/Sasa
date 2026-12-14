package io.flutter.view;

import android.graphics.SurfaceTexture;

/* loaded from: classes4.dex */
public interface TextureRegistry$SurfaceTextureEntry extends o {
    @Override // io.flutter.view.o
    /* synthetic */ long id();

    @Override // io.flutter.view.o
    /* synthetic */ void release();

    default void setOnFrameConsumedListener(l lVar) {
    }

    default void setOnTrimMemoryListener(m mVar) {
    }

    SurfaceTexture surfaceTexture();
}
