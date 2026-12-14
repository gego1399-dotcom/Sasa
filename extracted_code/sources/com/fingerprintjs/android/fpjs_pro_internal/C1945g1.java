package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.g1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1945g1 extends Lambda implements Function0<Integer> {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Qj.g f28084c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f28085d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1945g1(Qj.g gVar, String str) {
        super(0);
        this.f28084c = gVar;
        this.f28085d = str;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Integer invoke() {
        Qj.g gVar = this.f28084c;
        if (gVar.isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        MessageDigest messageDigest = MessageDigest.getInstance(P28427.C1806m2.f27639e.vD14832N6715());
        Intrinsics.checkNotNull(messageDigest);
        byte[] digest = messageDigest.digest(this.f28085d.getBytes(kotlin.text.a.f50919a));
        Intrinsics.checkNotNull(digest);
        Intrinsics.d(digest, "<this>");
        int i10 = 0;
        for (byte b7 : digest) {
            i10 += b7;
        }
        return Integer.valueOf(Math.floorMod(i10, gVar.isEmpty() ? 0 : (gVar.f12958b - gVar.f12957a) + 1) + gVar.f12957a);
    }
}
