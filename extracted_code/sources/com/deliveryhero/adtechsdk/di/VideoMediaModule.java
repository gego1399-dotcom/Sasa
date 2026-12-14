package com.deliveryhero.adtechsdk.di;

import c6.C1594g;
import com.deliveryhero.adtechsdk.data.mapper.MediaMapper;
import com.deliveryhero.adtechsdk.data.mapper.StoryMapper;
import com.deliveryhero.adtechsdk.data.mapper.VideoMapper;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016R!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/deliveryhero/adtechsdk/di/VideoMediaModule;", "Lcom/deliveryhero/adtechsdk/di/MediaModule;", "<init>", "()V", "initModule", "", "dependencies", "Lcom/deliveryhero/adtechsdk/di/CoreDependencies;", "mappers", "", "Lcom/deliveryhero/adtechsdk/data/mapper/MediaMapper;", "getMappers", "()Ljava/util/Set;", "mappers$delegate", "Lkotlin/Lazy;", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class VideoMediaModule implements MediaModule {

    /* renamed from: mappers$delegate, reason: from kotlin metadata */
    private final Lazy mappers = LazyKt.lazy(new C1594g(4));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set mappers_delegate$lambda$0() {
        VideoServices videoServices = VideoServices.INSTANCE;
        return ArraysKt.o0(new MediaMapper[]{new VideoMapper(videoServices.getVideoAssetDataSource()), new StoryMapper(videoServices.getVideoAssetDataSource())});
    }

    @Override // com.deliveryhero.adtechsdk.di.MediaModule
    public Set<MediaMapper> getMappers() {
        return (Set) this.mappers.getValue();
    }

    @Override // com.deliveryhero.adtechsdk.di.MediaModule
    public void initModule(CoreDependencies dependencies) {
        Intrinsics.d(dependencies, "dependencies");
        VideoServices.INSTANCE.attach(dependencies);
    }
}
