package me;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;

/* renamed from: me.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4251b implements InterfaceC4250a {

    /* renamed from: b, reason: collision with root package name */
    public static final Bd.a f51868b = new Bd.a(11);

    /* renamed from: a, reason: collision with root package name */
    public StringBuilder f51869a;

    static {
        new Bd.a(12);
    }

    @Override // me.InterfaceC4250a
    public final boolean a(byte[] bArr) {
        String str;
        try {
            str = ((CharsetDecoder) f51868b.get()).decode(ByteBuffer.wrap(bArr)).toString();
        } catch (CharacterCodingException unused) {
            str = null;
        }
        if (str == null) {
            return false;
        }
        this.f51869a.append(str);
        return true;
    }

    @Override // me.InterfaceC4250a
    public final D2.a b() {
        String sb2 = this.f51869a.toString();
        D2.a aVar = new D2.a(12);
        aVar.f3158b = sb2;
        return aVar;
    }
}
