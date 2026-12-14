package io.sentry.util;

import java.util.Arrays;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f49625a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    static {
        long[] jArr = new long[128];
        Arrays.fill(jArr, -1L);
        jArr[48] = 0;
        jArr[49] = 1;
        jArr[50] = 2;
        jArr[51] = 3;
        jArr[52] = 4;
        jArr[53] = 5;
        jArr[54] = 6;
        jArr[55] = 7;
        jArr[56] = 8;
        jArr[57] = 9;
        jArr[97] = 10;
        jArr[98] = 11;
        jArr[99] = 12;
        jArr[100] = 13;
        jArr[101] = 14;
        jArr[102] = 15;
        jArr[65] = 10;
        jArr[66] = 11;
        jArr[67] = 12;
        jArr[68] = 13;
        jArr[69] = 14;
        jArr[70] = 15;
    }

    public static void a(char[] cArr, long j10) {
        char[] cArr2 = f49625a;
        cArr[0] = cArr2[(int) (((-1152921504606846976L) & j10) >>> 60)];
        cArr[1] = cArr2[(int) ((1080863910568919040L & j10) >>> 56)];
        cArr[2] = cArr2[(int) ((67553994410557440L & j10) >>> 52)];
        cArr[3] = cArr2[(int) ((4222124650659840L & j10) >>> 48)];
        cArr[4] = cArr2[(int) ((263882790666240L & j10) >>> 44)];
        cArr[5] = cArr2[(int) ((16492674416640L & j10) >>> 40)];
        cArr[6] = cArr2[(int) ((1030792151040L & j10) >>> 36)];
        cArr[7] = cArr2[(int) ((64424509440L & j10) >>> 32)];
        cArr[8] = cArr2[(int) ((4026531840L & j10) >>> 28)];
        cArr[9] = cArr2[(int) ((251658240 & j10) >>> 24)];
        cArr[10] = cArr2[(int) ((15728640 & j10) >>> 20)];
        cArr[11] = cArr2[(int) ((983040 & j10) >>> 16)];
        cArr[12] = cArr2[(int) ((61440 & j10) >>> 12)];
        cArr[13] = cArr2[(int) ((3840 & j10) >>> 8)];
        cArr[14] = cArr2[(int) ((240 & j10) >>> 4)];
        cArr[15] = cArr2[(int) (j10 & 15)];
    }

    public static String b(UUID uuid) {
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        char[] cArr = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, r1[(int) (((-1152921504606846976L) & leastSignificantBits) >>> 60)], r1[(int) ((1080863910568919040L & leastSignificantBits) >>> 56)], r1[(int) ((67553994410557440L & leastSignificantBits) >>> 52)], r1[(int) ((4222124650659840L & leastSignificantBits) >>> 48)], r1[(int) ((263882790666240L & leastSignificantBits) >>> 44)], r1[(int) ((16492674416640L & leastSignificantBits) >>> 40)], r1[(int) ((1030792151040L & leastSignificantBits) >>> 36)], r1[(int) ((64424509440L & leastSignificantBits) >>> 32)], r1[(int) ((4026531840L & leastSignificantBits) >>> 28)], r1[(int) ((251658240 & leastSignificantBits) >>> 24)], r1[(int) ((15728640 & leastSignificantBits) >>> 20)], r1[(int) ((983040 & leastSignificantBits) >>> 16)], r1[(int) ((61440 & leastSignificantBits) >>> 12)], r1[(int) ((3840 & leastSignificantBits) >>> 8)], r1[(int) ((240 & leastSignificantBits) >>> 4)], r1[(int) (leastSignificantBits & 15)]};
        a(cArr, mostSignificantBits);
        char[] cArr2 = f49625a;
        return new String(cArr);
    }
}
