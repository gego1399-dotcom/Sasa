package com.deliveryhero.adtechsdk.presentation;

import A.B;
import j0.f;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/deliveryhero/adtechsdk/presentation/LoadConfig;", "", "minBufferMs", "", "maxBufferMs", "bufferForPlaybackMs", "bufferForPlaybackAfterRebufferMs", "backBufferDurationMs", "retainBackBufferFromKeyframe", "", "<init>", "(IIIIIZ)V", "getMinBufferMs", "()I", "getMaxBufferMs", "getBufferForPlaybackMs", "getBufferForPlaybackAfterRebufferMs", "getBackBufferDurationMs", "getRetainBackBufferFromKeyframe", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class LoadConfig {
    private final int backBufferDurationMs;
    private final int bufferForPlaybackAfterRebufferMs;
    private final int bufferForPlaybackMs;
    private final int maxBufferMs;
    private final int minBufferMs;
    private final boolean retainBackBufferFromKeyframe;

    public LoadConfig() {
        this(0, 0, 0, 0, 0, false, 63, null);
    }

    public static /* synthetic */ LoadConfig copy$default(LoadConfig loadConfig, int i10, int i11, int i12, int i13, int i14, boolean z5, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i10 = loadConfig.minBufferMs;
        }
        if ((i15 & 2) != 0) {
            i11 = loadConfig.maxBufferMs;
        }
        if ((i15 & 4) != 0) {
            i12 = loadConfig.bufferForPlaybackMs;
        }
        if ((i15 & 8) != 0) {
            i13 = loadConfig.bufferForPlaybackAfterRebufferMs;
        }
        if ((i15 & 16) != 0) {
            i14 = loadConfig.backBufferDurationMs;
        }
        if ((i15 & 32) != 0) {
            z5 = loadConfig.retainBackBufferFromKeyframe;
        }
        int i16 = i14;
        boolean z6 = z5;
        return loadConfig.copy(i10, i11, i12, i13, i16, z6);
    }

    /* renamed from: component1, reason: from getter */
    public final int getMinBufferMs() {
        return this.minBufferMs;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMaxBufferMs() {
        return this.maxBufferMs;
    }

    /* renamed from: component3, reason: from getter */
    public final int getBufferForPlaybackMs() {
        return this.bufferForPlaybackMs;
    }

    /* renamed from: component4, reason: from getter */
    public final int getBufferForPlaybackAfterRebufferMs() {
        return this.bufferForPlaybackAfterRebufferMs;
    }

    /* renamed from: component5, reason: from getter */
    public final int getBackBufferDurationMs() {
        return this.backBufferDurationMs;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getRetainBackBufferFromKeyframe() {
        return this.retainBackBufferFromKeyframe;
    }

    public final LoadConfig copy(int minBufferMs, int maxBufferMs, int bufferForPlaybackMs, int bufferForPlaybackAfterRebufferMs, int backBufferDurationMs, boolean retainBackBufferFromKeyframe) {
        return new LoadConfig(minBufferMs, maxBufferMs, bufferForPlaybackMs, bufferForPlaybackAfterRebufferMs, backBufferDurationMs, retainBackBufferFromKeyframe);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoadConfig)) {
            return false;
        }
        LoadConfig loadConfig = (LoadConfig) other;
        return this.minBufferMs == loadConfig.minBufferMs && this.maxBufferMs == loadConfig.maxBufferMs && this.bufferForPlaybackMs == loadConfig.bufferForPlaybackMs && this.bufferForPlaybackAfterRebufferMs == loadConfig.bufferForPlaybackAfterRebufferMs && this.backBufferDurationMs == loadConfig.backBufferDurationMs && this.retainBackBufferFromKeyframe == loadConfig.retainBackBufferFromKeyframe;
    }

    public final int getBackBufferDurationMs() {
        return this.backBufferDurationMs;
    }

    public final int getBufferForPlaybackAfterRebufferMs() {
        return this.bufferForPlaybackAfterRebufferMs;
    }

    public final int getBufferForPlaybackMs() {
        return this.bufferForPlaybackMs;
    }

    public final int getMaxBufferMs() {
        return this.maxBufferMs;
    }

    public final int getMinBufferMs() {
        return this.minBufferMs;
    }

    public final boolean getRetainBackBufferFromKeyframe() {
        return this.retainBackBufferFromKeyframe;
    }

    public int hashCode() {
        return Boolean.hashCode(this.retainBackBufferFromKeyframe) + B.e(this.backBufferDurationMs, B.e(this.bufferForPlaybackAfterRebufferMs, B.e(this.bufferForPlaybackMs, B.e(this.maxBufferMs, Integer.hashCode(this.minBufferMs) * 31, 31), 31), 31), 31);
    }

    public String toString() {
        int i10 = this.minBufferMs;
        int i11 = this.maxBufferMs;
        int i12 = this.bufferForPlaybackMs;
        int i13 = this.bufferForPlaybackAfterRebufferMs;
        int i14 = this.backBufferDurationMs;
        boolean z5 = this.retainBackBufferFromKeyframe;
        StringBuilder k10 = f.k(i10, i11, "LoadConfig(minBufferMs=", ", maxBufferMs=", ", bufferForPlaybackMs=");
        B.w(k10, i12, ", bufferForPlaybackAfterRebufferMs=", i13, ", backBufferDurationMs=");
        k10.append(i14);
        k10.append(", retainBackBufferFromKeyframe=");
        k10.append(z5);
        k10.append(")");
        return k10.toString();
    }

    public LoadConfig(int i10, int i11, int i12, int i13, int i14, boolean z5) {
        this.minBufferMs = i10;
        this.maxBufferMs = i11;
        this.bufferForPlaybackMs = i12;
        this.bufferForPlaybackAfterRebufferMs = i13;
        this.backBufferDurationMs = i14;
        this.retainBackBufferFromKeyframe = z5;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ LoadConfig(int r2, int r3, int r4, int r5, int r6, boolean r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
        /*
            r1 = this;
            r9 = r8 & 1
            if (r9 == 0) goto L6
            r2 = 5000(0x1388, float:7.006E-42)
        L6:
            r9 = r8 & 2
            if (r9 == 0) goto Lc
            r3 = 15000(0x3a98, float:2.102E-41)
        Lc:
            r9 = r8 & 4
            if (r9 == 0) goto L12
            r4 = 500(0x1f4, float:7.0E-43)
        L12:
            r9 = r8 & 8
            if (r9 == 0) goto L18
            r5 = 1000(0x3e8, float:1.401E-42)
        L18:
            r9 = r8 & 16
            r0 = 0
            if (r9 == 0) goto L1e
            r6 = r0
        L1e:
            r8 = r8 & 32
            if (r8 == 0) goto L2a
            r9 = r0
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            goto L31
        L2a:
            r9 = r7
            r8 = r6
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
        L31:
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.presentation.LoadConfig.<init>(int, int, int, int, int, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
