package com.deliveryhero.perseus.common;

import Qj.c;
import com.adjust.sdk.Constants;
import java.nio.charset.Charset;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;
import xj.C5226j;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\f\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/deliveryhero/perseus/common/PerseusRandomIdGenerator;", "", "<init>", "()V", "alphanumericSet", "", "", "generateRandomNumber", "", "getAlphaNumericString", "", "perseus.common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PerseusRandomIdGenerator {
    public static final PerseusRandomIdGenerator INSTANCE = new PerseusRandomIdGenerator();
    private static final Set<Character> alphanumericSet;

    static {
        C5226j c5226j = new C5226j();
        CollectionsKt__MutableCollectionsKt.addAll(c5226j, new c('a', 'z'));
        CollectionsKt__MutableCollectionsKt.addAll(c5226j, new c('A', 'Z'));
        CollectionsKt__MutableCollectionsKt.addAll(c5226j, new c('0', '9'));
        alphanumericSet = o.b(c5226j);
    }

    private PerseusRandomIdGenerator() {
    }

    public final long generateRandomNumber() {
        long pow = (long) Math.pow(10.0d, 17.0d);
        return ThreadLocalRandom.current().nextLong(pow, 10 * pow);
    }

    public final String getAlphaNumericString() {
        byte[] bArr = new byte[256];
        new Random().nextBytes(bArr);
        Charset forName = Charset.forName(Constants.ENCODING);
        Intrinsics.c(forName, "forName(...)");
        String str = new String(bArr, forName);
        StringBuffer stringBuffer = new StringBuffer();
        int length = str.length();
        int i10 = 10;
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = str.charAt(i11);
            if (alphanumericSet.contains(Character.valueOf(charAt)) && i10 > 0) {
                stringBuffer.append(charAt);
                i10--;
            }
        }
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.c(stringBuffer2, "toString(...)");
        return stringBuffer2;
    }
}
