package com.deliveryhero.adtechsdk.di;

import com.deliveryhero.adtechsdk.data.mapper.MediaMapper;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/deliveryhero/adtechsdk/di/MediaModule;", "", "initModule", "", "dependencies", "Lcom/deliveryhero/adtechsdk/di/CoreDependencies;", "mappers", "", "Lcom/deliveryhero/adtechsdk/data/mapper/MediaMapper;", "getMappers", "()Ljava/util/Set;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public interface MediaModule {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class DefaultImpls {
        public static void initModule(MediaModule mediaModule, CoreDependencies dependencies) {
            Intrinsics.d(dependencies, "dependencies");
        }
    }

    Set<MediaMapper> getMappers();

    void initModule(CoreDependencies dependencies);
}
