package li;

import androidx.media3.exoplayer.ExoPlayer;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.n;
import ji.AbstractC3945A;
import ji.h;

/* renamed from: li.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4165b extends AbstractC3945A implements n {

    /* renamed from: g, reason: collision with root package name */
    public boolean f51480g;

    @Override // ji.AbstractC3945A
    public final h a(ExoPlayer exoPlayer, TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer) {
        if (textureRegistry$SurfaceProducer == null) {
            throw new IllegalArgumentException("surfaceProducer cannot be null to create an ExoPlayerEventListener for TextureVideoPlayer.");
        }
        return new C4164a(exoPlayer, this.f50069b, textureRegistry$SurfaceProducer.handlesCropAndRotation());
    }

    @Override // ji.AbstractC3945A
    public final void b() {
        super.b();
        this.f50070c.release();
    }
}
