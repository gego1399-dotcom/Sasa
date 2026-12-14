package com.fingerprintjs.android.fpjs_pro_internal;

import java.io.ByteArrayInputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterInputStream;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()[B"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.s1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1999s1 extends Lambda implements Function0<byte[]> {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f28417c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1999s1(byte[] bArr) {
        super(0);
        this.f28417c = bArr;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final byte[] invoke() {
        DeflaterInputStream deflaterInputStream = new DeflaterInputStream(new ByteArrayInputStream(this.f28417c), new Deflater(-1, true));
        try {
            byte[] R5 = A2.k.R(deflaterInputStream);
            deflaterInputStream.close();
            return R5;
        } finally {
        }
    }
}
