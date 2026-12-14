package com.facebook;

import Fb.r;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nc.C4413s;
import ya.i;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/FacebookRequestError;", "Landroid/os/Parcelable;", "ya/l", "nc/s", "facebook-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes.dex */
public final class FacebookRequestError implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    public final int f26762a;

    /* renamed from: b, reason: collision with root package name */
    public final int f26763b;

    /* renamed from: c, reason: collision with root package name */
    public final int f26764c;

    /* renamed from: d, reason: collision with root package name */
    public final String f26765d;

    /* renamed from: e, reason: collision with root package name */
    public final String f26766e;

    /* renamed from: f, reason: collision with root package name */
    public final String f26767f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f26768g;

    /* renamed from: h, reason: collision with root package name */
    public final String f26769h;

    /* renamed from: i, reason: collision with root package name */
    public final i f26770i;

    /* renamed from: j, reason: collision with root package name */
    public static final C4413s f26761j = new C4413s(11);
    public static final Parcelable.Creator<FacebookRequestError> CREATOR = new r(13);

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a1, code lost:
    
        if (r2.contains(java.lang.Integer.valueOf(r3)) != false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FacebookRequestError(int r1, int r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.Object r8, ya.i r9, boolean r10) {
        /*
            r0 = this;
            r0.<init>()
            r0.f26762a = r1
            r0.f26763b = r2
            r0.f26764c = r3
            r0.f26765d = r4
            r0.f26766e = r6
            r0.f26767f = r7
            r0.f26768g = r8
            r0.f26769h = r5
            nc.s r1 = com.facebook.FacebookRequestError.f26761j
            ya.l r4 = ya.l.f58426b
            if (r9 == 0) goto L1d
            r0.f26770i = r9
            goto La4
        L1d:
            ya.q r5 = new ya.q
            java.lang.String r6 = r0.a()
            r5.<init>(r0, r6)
            r0.f26770i = r5
            Na.m r5 = r1.d()
            java.util.Map r6 = r5.f10673b
            java.util.Map r7 = r5.f10674c
            java.util.Map r5 = r5.f10672a
            ya.l r8 = ya.l.f58427c
            if (r10 == 0) goto L39
        L36:
            r4 = r8
            goto La4
        L39:
            if (r5 == 0) goto L5c
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            boolean r9 = r5.containsKey(r9)
            if (r9 == 0) goto L5c
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            java.lang.Object r5 = r5.get(r9)
            java.util.Set r5 = (java.util.Set) r5
            if (r5 == 0) goto La4
            java.lang.Integer r9 = java.lang.Integer.valueOf(r3)
            boolean r5 = r5.contains(r9)
            if (r5 == 0) goto L5c
            goto La4
        L5c:
            if (r7 == 0) goto L81
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            boolean r5 = r7.containsKey(r5)
            if (r5 == 0) goto L81
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            java.lang.Object r5 = r7.get(r5)
            java.util.Set r5 = (java.util.Set) r5
            if (r5 == 0) goto L7e
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            boolean r5 = r5.contains(r7)
            if (r5 == 0) goto L81
        L7e:
            ya.l r4 = ya.l.f58425a
            goto La4
        L81:
            if (r6 == 0) goto La4
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            boolean r5 = r6.containsKey(r5)
            if (r5 == 0) goto La4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r6.get(r2)
            java.util.Set r2 = (java.util.Set) r2
            if (r2 == 0) goto L36
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            boolean r2 = r2.contains(r3)
            if (r2 == 0) goto La4
            goto L36
        La4:
            r1.d()
            int[] r1 = Na.AbstractC0616l.f10669a
            int r2 = r4.ordinal()
            r1 = r1[r2]
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.FacebookRequestError.<init>(int, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Object, ya.i, boolean):void");
    }

    public final String a() {
        String str = this.f26769h;
        if (str != null) {
            return str;
        }
        i iVar = this.f26770i;
        if (iVar == null) {
            return null;
        }
        return iVar.getLocalizedMessage();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        String str = "{HttpStatus: " + this.f26762a + ", errorCode: " + this.f26763b + ", subErrorCode: " + this.f26764c + ", errorType: " + this.f26765d + ", errorMessage: " + a() + "}";
        Intrinsics.c(str, "StringBuilder(\"{HttpStatus: \")\n        .append(requestStatusCode)\n        .append(\", errorCode: \")\n        .append(errorCode)\n        .append(\", subErrorCode: \")\n        .append(subErrorCode)\n        .append(\", errorType: \")\n        .append(errorType)\n        .append(\", errorMessage: \")\n        .append(errorMessage)\n        .append(\"}\")\n        .toString()");
        return str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i10) {
        Intrinsics.d(out, "out");
        out.writeInt(this.f26762a);
        out.writeInt(this.f26763b);
        out.writeInt(this.f26764c);
        out.writeString(this.f26765d);
        out.writeString(a());
        out.writeString(this.f26766e);
        out.writeString(this.f26767f);
    }

    public FacebookRequestError(Exception exc) {
        this(-1, -1, -1, null, null, null, null, null, exc instanceof i ? (i) exc : new i(exc), false);
    }

    public FacebookRequestError(int i10, String str, String str2) {
        this(-1, i10, -1, str, str2, null, null, null, null, false);
    }
}
