package x3;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import r2.AbstractC4687a;
import t3.C4849a;
import z2.D;
import za.f;

/* renamed from: x3.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5181a extends AbstractC4687a {

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f57381d = Pattern.compile("(.+?)='(.*?)';", 32);

    /* renamed from: b, reason: collision with root package name */
    public final CharsetDecoder f57382b;

    /* renamed from: c, reason: collision with root package name */
    public final CharsetDecoder f57383c;

    public C5181a() {
        super(1);
        this.f57382b = StandardCharsets.UTF_8.newDecoder();
        this.f57383c = StandardCharsets.ISO_8859_1.newDecoder();
    }

    @Override // r2.AbstractC4687a
    public final D d(C4849a c4849a, ByteBuffer byteBuffer) {
        String str;
        CharsetDecoder charsetDecoder = this.f57383c;
        CharsetDecoder charsetDecoder2 = this.f57382b;
        String str2 = null;
        try {
            str = charsetDecoder2.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String charBuffer = charsetDecoder.decode(byteBuffer).toString();
                charsetDecoder.reset();
                byteBuffer.rewind();
                str = charBuffer;
            } catch (CharacterCodingException unused2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                str = null;
            } catch (Throwable th2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                throw th2;
            }
        } finally {
            charsetDecoder2.reset();
            byteBuffer.rewind();
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (str == null) {
            return new D(new C5183c(bArr, null, null));
        }
        Matcher matcher = f57381d.matcher(str);
        String str3 = null;
        for (int i10 = 0; matcher.find(i10); i10 = matcher.end()) {
            String group = matcher.group(1);
            String group2 = matcher.group(2);
            if (group != null) {
                String C02 = f.C0(group);
                C02.getClass();
                if (C02.equals("streamurl")) {
                    str3 = group2;
                } else if (C02.equals("streamtitle")) {
                    str2 = group2;
                }
            }
        }
        return new D(new C5183c(bArr, str2, str3));
    }
}
