package com.google.android.play.core.review;

import android.app.PendingIntent;

/* loaded from: classes3.dex */
final class zza extends ReviewInfo {

    /* renamed from: a, reason: collision with root package name */
    public final PendingIntent f31507a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f31508b;

    public zza(PendingIntent pendingIntent, boolean z5) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f31507a = pendingIntent;
        this.f31508b = z5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReviewInfo) {
            zza zzaVar = (zza) ((ReviewInfo) obj);
            if (this.f31507a.equals(zzaVar.f31507a) && this.f31508b == zzaVar.f31508b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f31507a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f31508b ? 1237 : 1231);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f31507a.toString() + ", isNoOp=" + this.f31508b + "}";
    }
}
