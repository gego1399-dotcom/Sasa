package yl;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Ti.a f58611a;

    /* renamed from: b, reason: collision with root package name */
    public final CharsetDecoder f58612b;

    /* renamed from: c, reason: collision with root package name */
    public final ByteBuffer f58613c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f58614d;

    /* renamed from: e, reason: collision with root package name */
    public char f58615e;

    public h(Ti.a aVar, Charset charset) {
        byte[] bArr;
        Intrinsics.d(charset, "charset");
        this.f58611a = aVar;
        CharsetDecoder newDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetDecoder onUnmappableCharacter = newDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        Intrinsics.c(onUnmappableCharacter, "onUnmappableCharacter(...)");
        this.f58612b = onUnmappableCharacter;
        C5359e c5359e = C5359e.f58607b;
        synchronized (c5359e) {
            kotlin.collections.m mVar = (kotlin.collections.m) c5359e.f1059a;
            byte[] bArr2 = (byte[]) (mVar.isEmpty() ? null : mVar.removeLast());
            bArr = bArr2 != null ? bArr2 : null;
        }
        ByteBuffer wrap = ByteBuffer.wrap(bArr == null ? new byte[8196] : bArr);
        Intrinsics.c(wrap, "wrap(...)");
        this.f58613c = wrap;
        wrap.flip();
    }

    public final int a(char[] cArr, int i10, int i11) {
        int i12;
        CharsetDecoder charsetDecoder;
        char c2;
        if (i11 == 0) {
            return 0;
        }
        if (i10 < 0 || i10 >= cArr.length || i11 < 0 || i10 + i11 > cArr.length) {
            StringBuilder k10 = j0.f.k(i10, i11, "Unexpected arguments: ", ", ", ", ");
            k10.append(cArr.length);
            throw new IllegalArgumentException(k10.toString().toString());
        }
        boolean z5 = true;
        if (this.f58614d) {
            cArr[i10] = this.f58615e;
            i10++;
            i11--;
            this.f58614d = false;
            if (i11 == 0) {
                return 1;
            }
            i12 = 1;
        } else {
            i12 = 0;
        }
        if (i11 == 1) {
            if (this.f58614d) {
                this.f58614d = false;
                c2 = this.f58615e;
            } else {
                char[] cArr2 = new char[2];
                int a2 = a(cArr2, 0, 2);
                if (a2 == -1) {
                    c2 = 65535;
                } else if (a2 == 1) {
                    c2 = cArr2[0];
                } else {
                    if (a2 != 2) {
                        throw new IllegalStateException(("Unreachable state: " + a2).toString());
                    }
                    this.f58615e = cArr2[1];
                    this.f58614d = true;
                    c2 = cArr2[0];
                }
            }
            if (c2 != 65535) {
                cArr[i10] = c2;
                return i12 + 1;
            }
            if (i12 == 0) {
                return -1;
            }
            return i12;
        }
        CharBuffer wrap = CharBuffer.wrap(cArr, i10, i11);
        if (wrap.position() != 0) {
            wrap = wrap.slice();
        }
        CharBuffer charBuffer = wrap;
        boolean z6 = false;
        while (true) {
            charsetDecoder = this.f58612b;
            ByteBuffer byteBuffer = this.f58613c;
            CoderResult decode = charsetDecoder.decode(byteBuffer, charBuffer, z6);
            if (decode.isUnderflow()) {
                if (z6 || !charBuffer.hasRemaining()) {
                    break;
                }
                byteBuffer.compact();
                try {
                    int limit = byteBuffer.limit();
                    int position = byteBuffer.position();
                    int read = this.f58611a.read(byteBuffer.array(), byteBuffer.arrayOffset() + position, position <= limit ? limit - position : 0);
                    if (read >= 0) {
                        byteBuffer.position(position + read);
                        byteBuffer.flip();
                        read = byteBuffer.remaining();
                    }
                    if (read < 0) {
                        if (charBuffer.position() == 0 && !byteBuffer.hasRemaining()) {
                            break;
                        }
                        charsetDecoder.reset();
                        z6 = true;
                    } else {
                        continue;
                    }
                } finally {
                    byteBuffer.flip();
                }
            } else {
                if (decode.isOverflow()) {
                    charBuffer.position();
                    break;
                }
                decode.throwException();
            }
        }
        z5 = z6;
        if (z5) {
            charsetDecoder.reset();
        }
        return (charBuffer.position() != 0 ? charBuffer.position() : -1) + i12;
    }
}
