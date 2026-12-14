package com.deliveryhero.adtechsdk.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/deliveryhero/adtechsdk/presentation/AdPlayerConfig;", "", "loadConfig", "Lcom/deliveryhero/adtechsdk/presentation/LoadConfig;", "autoPrepare", "", "<init>", "(Lcom/deliveryhero/adtechsdk/presentation/LoadConfig;Z)V", "getLoadConfig", "()Lcom/deliveryhero/adtechsdk/presentation/LoadConfig;", "getAutoPrepare", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AdPlayerConfig {
    private final boolean autoPrepare;
    private final LoadConfig loadConfig;

    /* JADX WARN: Multi-variable type inference failed */
    public AdPlayerConfig() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ AdPlayerConfig copy$default(AdPlayerConfig adPlayerConfig, LoadConfig loadConfig, boolean z5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            loadConfig = adPlayerConfig.loadConfig;
        }
        if ((i10 & 2) != 0) {
            z5 = adPlayerConfig.autoPrepare;
        }
        return adPlayerConfig.copy(loadConfig, z5);
    }

    /* renamed from: component1, reason: from getter */
    public final LoadConfig getLoadConfig() {
        return this.loadConfig;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getAutoPrepare() {
        return this.autoPrepare;
    }

    public final AdPlayerConfig copy(LoadConfig loadConfig, boolean autoPrepare) {
        Intrinsics.d(loadConfig, "loadConfig");
        return new AdPlayerConfig(loadConfig, autoPrepare);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdPlayerConfig)) {
            return false;
        }
        AdPlayerConfig adPlayerConfig = (AdPlayerConfig) other;
        return Intrinsics.areEqual(this.loadConfig, adPlayerConfig.loadConfig) && this.autoPrepare == adPlayerConfig.autoPrepare;
    }

    public final boolean getAutoPrepare() {
        return this.autoPrepare;
    }

    public final LoadConfig getLoadConfig() {
        return this.loadConfig;
    }

    public int hashCode() {
        return Boolean.hashCode(this.autoPrepare) + (this.loadConfig.hashCode() * 31);
    }

    public String toString() {
        return "AdPlayerConfig(loadConfig=" + this.loadConfig + ", autoPrepare=" + this.autoPrepare + ")";
    }

    public AdPlayerConfig(LoadConfig loadConfig, boolean z5) {
        Intrinsics.d(loadConfig, "loadConfig");
        this.loadConfig = loadConfig;
        this.autoPrepare = z5;
    }

    public /* synthetic */ AdPlayerConfig(LoadConfig loadConfig, boolean z5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new LoadConfig(0, 0, 0, 0, 0, false, 63, null) : loadConfig, (i10 & 2) != 0 ? true : z5);
    }
}
