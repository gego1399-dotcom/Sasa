package com.incognia.internal;

/* loaded from: classes4.dex */
public abstract class cQM extends Exception {

    /* renamed from: W, reason: collision with root package name */
    public final Throwable f37041W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37042b;

    public cQM(String str, Throwable th2) {
        super(str);
        this.f37042b = str;
        this.f37041W = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f37041W;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f37042b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cQM(String str, Throwable th2, int i10) {
        super(str);
        th2 = (i10 & 8) != 0 ? null : th2;
        this.f37042b = str;
        this.f37041W = th2;
    }
}
