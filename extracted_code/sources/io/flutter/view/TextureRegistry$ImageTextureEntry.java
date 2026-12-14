package io.flutter.view;

import android.media.Image;

/* loaded from: classes4.dex */
public interface TextureRegistry$ImageTextureEntry extends o {
    @Override // io.flutter.view.o
    /* synthetic */ long id();

    void pushImage(Image image);

    @Override // io.flutter.view.o
    /* synthetic */ void release();
}
