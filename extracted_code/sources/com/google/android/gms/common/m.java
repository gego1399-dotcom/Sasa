package com.google.android.gms.common;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Hex;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final /* synthetic */ class m implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f29127a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29128b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f29129c;

    public /* synthetic */ m(boolean z5, String str, l lVar) {
        this.f29127a = z5;
        this.f29128b = str;
        this.f29129c = lVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        MessageDigest messageDigest;
        int i10 = 0;
        boolean z5 = this.f29127a;
        String str = this.f29128b;
        l lVar = this.f29129c;
        String str2 = (z5 || !o.d(str, lVar, true, false).f29159a) ? "not allowed" : "debug cert rejected";
        while (true) {
            if (i10 >= 2) {
                messageDigest = null;
                break;
            }
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                break;
            }
            i10++;
        }
        Preconditions.checkNotNull(messageDigest);
        return str2 + ": pkg=" + str + ", sha256=" + Hex.bytesToStringLowercase(messageDigest.digest(lVar.f29123r)) + ", atk=" + z5 + ", ver=12451000.false";
    }
}
