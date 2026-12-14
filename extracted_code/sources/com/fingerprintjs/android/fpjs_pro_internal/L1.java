package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "a", "(B)Ljava/lang/CharSequence;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class L1 extends Lambda implements Function1<Byte, CharSequence> {

    /* renamed from: c, reason: collision with root package name */
    public static final L1 f27240c = new L1(1);

    /* renamed from: d, reason: collision with root package name */
    public static int f27241d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27242e = 1;

    public L1() {
        super(1);
    }

    public final CharSequence a(byte b7) {
        f27242e = (f27241d + 113) % 128;
        String format = String.format("%02x", Byte.valueOf(b7));
        int i10 = f27242e + 83;
        f27241d = i10 % 128;
        if (i10 % 2 == 0) {
            return format;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ CharSequence invoke(Byte b7) {
        int i10 = f27241d;
        int i11 = (i10 ^ 125) + ((i10 & 125) << 1);
        f27242e = i11 % 128;
        int i12 = i11 % 2;
        byte byteValue = b7.byteValue();
        if (i12 != 0) {
            return a(byteValue);
        }
        a(byteValue);
        throw null;
    }
}
