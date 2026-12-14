package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.io.ByteArrayInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()[B"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.r1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1995r1 extends Lambda implements Function0<byte[]> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28378d;

    /* renamed from: e, reason: collision with root package name */
    public static int f28379e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f28380c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1995r1(byte[] bArr) {
        super(0);
        this.f28380c = bArr;
    }

    public static int b() {
        int i10 = f28378d;
        int i11 = i10 % 5269945;
        f28378d = i10 + 1;
        if (i11 != 0) {
            return f28379e;
        }
        int b7 = AbstractC1704b.b();
        f28379e = b7;
        return b7;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final byte[] invoke() {
        InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(this.f28380c), new Inflater(true));
        try {
            byte[] R5 = A2.k.R(inflaterInputStream);
            inflaterInputStream.close();
            return R5;
        } finally {
        }
    }
}
