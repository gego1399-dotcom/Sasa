package bl;

import W4.p;
import a4.C1123a;
import com.adjust.sdk.Constants;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f23233a = {1, 10, 100, 1000, HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 100000, 1000000, ExceptionCode.CRASH_EXCEPTION, 100000000, 1000000000};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f23234b = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f23235c = {3, 6};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f23236d = {1, 2, 4, 5, 7, 8};

    public static final void a(StringBuilder sb2, StringBuilder sb3, int i10) {
        if (i10 < 10) {
            sb2.append('0');
        }
        sb3.append(i10);
    }

    public static d b(int i10, long j10) {
        long j11 = i10;
        long j12 = j11 / 1000000000;
        if ((j11 ^ 1000000000) < 0 && j12 * 1000000000 != j11) {
            j12--;
        }
        long j13 = j10 + j12;
        if ((j10 ^ j13) < 0 && (j12 ^ j10) >= 0) {
            return j10 > 0 ? d.f23229d : d.f23228c;
        }
        if (j13 < -31557014167219200L) {
            return d.f23228c;
        }
        if (j13 > 31556889864403199L) {
            return d.f23229d;
        }
        long j14 = j11 % 1000000000;
        return new d(j13, (int) (j14 + ((((j14 ^ 1000000000) & ((-j14) | j14)) >> 63) & 1000000000)));
    }

    public static i c() {
        return i.f23239e;
    }

    public static final long d(long j10) {
        if (j10 < 0) {
            io.sentry.util.g gVar = C1543a.f23213b;
            return C1543a.f23215d;
        }
        io.sentry.util.g gVar2 = C1543a.f23213b;
        return C1543a.f23214c;
    }

    public static final C1123a e(CharSequence charSequence, String str, int i10, Function1 function1) {
        char charAt = charSequence.charAt(i10);
        if (((Boolean) function1.invoke(Character.valueOf(charAt))).booleanValue()) {
            return null;
        }
        return f(charSequence, "Expected " + str + ", but got '" + charAt + "' at position " + i10);
    }

    public static final C1123a f(CharSequence charSequence, String str) {
        StringBuilder o3 = j0.f.o(str, " when parsing an Instant from \"");
        o3.append(j(charSequence, 64));
        o3.append('\"');
        return new C1123a(charSequence, o3.toString());
    }

    public static final int g(CharSequence charSequence, int i10) {
        return (charSequence.charAt(i10 + 1) - '0') + ((charSequence.charAt(i10) - '0') * 10);
    }

    public static d h(String input) {
        int i10;
        g e10;
        int i11;
        int c2;
        int i12;
        int i13;
        long j10;
        char charAt;
        char charAt2;
        Intrinsics.d(input, "input");
        if (input.length() == 0) {
            e10 = new C1123a(input, "An empty string is not a valid Instant");
        } else {
            char charAt3 = input.charAt(0);
            if (charAt3 == '+' || charAt3 == '-') {
                i10 = 1;
            } else {
                i10 = 0;
                charAt3 = ' ';
            }
            int i14 = 0;
            int i15 = i10;
            while (i15 < input.length() && '0' <= (charAt2 = input.charAt(i15)) && charAt2 < ':') {
                i14 = (i14 * 10) + (input.charAt(i15) - '0');
                i15++;
            }
            int i16 = i15 - i10;
            if (i16 > 10) {
                e10 = f(input, "Expected at most 10 digits for the year number, got " + i16 + " digits");
            } else if (i16 == 10 && Intrinsics.e(input.charAt(i10), 50) >= 0) {
                e10 = f(input, "Expected at most 9 digits for the year number or year 1000000000, got " + i16 + " digits");
            } else if (i16 < 4) {
                e10 = f(input, "The year number must be padded to 4 digits, got " + i16 + " digits");
            } else if (charAt3 == '+' && i16 == 4) {
                e10 = f(input, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
            } else if (charAt3 != ' ' || i16 == 4) {
                if (charAt3 == '-') {
                    i14 = -i14;
                }
                int i17 = i15 + 16;
                if (input.length() >= i17) {
                    C1123a e11 = e(input, "'-'", i15, new p(17));
                    if (e11 == null) {
                        e10 = e(input, "'-'", i15 + 3, new p(18));
                        if (e10 == null && (e10 = e(input, "'T' or 't'", i15 + 6, new p(19))) == null && (e10 = e(input, "':'", i15 + 9, new p(20))) == null && (e10 = e(input, "':'", i15 + 12, new p(21))) == null) {
                            for (int i18 = 0; i18 < 10; i18++) {
                                e11 = e(input, "an ASCII digit", f23234b[i18] + i15, new p(22));
                                if (e11 == null) {
                                }
                            }
                            int g8 = g(input, i15 + 1);
                            int g9 = g(input, i15 + 4);
                            int g10 = g(input, i15 + 7);
                            int g11 = g(input, i15 + 10);
                            int g12 = g(input, i15 + 13);
                            int i19 = i15 + 15;
                            if (input.charAt(i19) == '.') {
                                i19 = i17;
                                int i20 = 0;
                                while (i19 < input.length() && '0' <= (charAt = input.charAt(i19)) && charAt < ':') {
                                    i20 = (i20 * 10) + (input.charAt(i19) - '0');
                                    i19++;
                                }
                                int i21 = i19 - i17;
                                if (1 > i21 || i21 >= 10) {
                                    e10 = f(input, "1..9 digits are supported for the fraction of the second, got " + i21 + " digits");
                                } else {
                                    i11 = i20 * f23233a[9 - i21];
                                }
                            } else {
                                i11 = 0;
                            }
                            if (i19 >= input.length()) {
                                e10 = f(input, "The UTC offset at the end of the string is missing");
                            } else {
                                char charAt4 = input.charAt(i19);
                                if (charAt4 == '+' || charAt4 == '-') {
                                    int length = input.length() - i19;
                                    if (length > 9) {
                                        e10 = f(input, "The UTC offset string \"" + j(input.subSequence(i19, input.length()).toString(), 16) + "\" is too long");
                                    } else if (length % 3 != 0) {
                                        e10 = f(input, "Invalid UTC offset string \"" + input.subSequence(i19, input.length()).toString() + '\"');
                                    } else {
                                        int i22 = 0;
                                        for (int i23 = 2; i22 < i23; i23 = 2) {
                                            int i24 = i19 + f23235c[i22];
                                            if (i24 >= input.length()) {
                                                break;
                                            }
                                            if (input.charAt(i24) != ':') {
                                                StringBuilder l10 = j0.f.l(i24, "Expected ':' at index ", ", got '");
                                                l10.append(input.charAt(i24));
                                                l10.append('\'');
                                                e10 = f(input, l10.toString());
                                                break;
                                            }
                                            i22++;
                                        }
                                        int i25 = 0;
                                        while (i25 < 6 && (i12 = f23236d[i25] + i19) < input.length()) {
                                            char charAt5 = input.charAt(i12);
                                            int i26 = i25;
                                            if ('0' > charAt5 || charAt5 >= ':') {
                                                StringBuilder l11 = j0.f.l(i12, "Expected an ASCII digit at index ", ", got '");
                                                l11.append(input.charAt(i12));
                                                l11.append('\'');
                                                e10 = f(input, l11.toString());
                                                break;
                                            }
                                            i25 = i26 + 1;
                                        }
                                        int g13 = g(input, i19 + 1);
                                        int g14 = length > 3 ? g(input, i19 + 4) : 0;
                                        int g15 = length > 6 ? g(input, i19 + 7) : 0;
                                        if (g14 > 59) {
                                            e10 = f(input, "Expected offset-minute-of-hour in 0..59, got " + g14);
                                        } else if (g15 > 59) {
                                            e10 = f(input, "Expected offset-second-of-minute in 0..59, got " + g15);
                                        } else if (g13 <= 17 || (g13 == 18 && g14 == 0 && g15 == 0)) {
                                            c2 = j0.f.c(g14, 60, g13 * 3600, g15) * (charAt4 == '-' ? -1 : 1);
                                            if (1 <= g8 || g8 >= 13) {
                                                e10 = f(input, "Expected a month number in 1..12, got " + g8);
                                            } else {
                                                if (1 <= g9) {
                                                    int i27 = i14 & 3;
                                                    if (g9 <= (g8 != 2 ? (g8 == 4 || g8 == 6 || g8 == 9 || g8 == 11) ? 30 : 31 : i27 == 0 && (i14 % 100 != 0 || i14 % Constants.MINIMAL_ERROR_STATUS_CODE == 0) ? 29 : 28)) {
                                                        if (g10 > 23) {
                                                            e10 = f(input, "Expected hour in 0..23, got " + g10);
                                                        } else if (g11 > 59) {
                                                            e10 = f(input, "Expected minute-of-hour in 0..59, got " + g11);
                                                        } else if (g12 > 59) {
                                                            e10 = f(input, "Expected second-of-minute in 0..59, got " + g12);
                                                        } else {
                                                            long j11 = i14;
                                                            long j12 = 365 * j11;
                                                            if (j11 >= 0) {
                                                                i13 = g12;
                                                                j10 = ((j11 + 399) / Constants.MINIMAL_ERROR_STATUS_CODE) + (((3 + j11) / 4) - ((99 + j11) / 100)) + j12;
                                                            } else {
                                                                i13 = g12;
                                                                j10 = j12 - ((j11 / (-400)) + ((j11 / (-4)) - (j11 / (-100))));
                                                            }
                                                            long j13 = j10 + (((g8 * 367) - 362) / 12) + (g9 - 1);
                                                            if (g8 > 2) {
                                                                j13 = (i27 != 0 || (i14 % 100 == 0 && i14 % Constants.MINIMAL_ERROR_STATUS_CODE != 0)) ? j13 - 2 : (-1) + j13;
                                                            }
                                                            e10 = new S3.f((((j13 - 719528) * RemoteMessageConst.DEFAULT_TTL) + j0.f.c(g11, 60, g10 * 3600, i13)) - c2, i11);
                                                        }
                                                    }
                                                }
                                                StringBuilder k10 = j0.f.k(g8, i14, "Expected a valid day-of-month for month ", " of year ", ", got ");
                                                k10.append(g9);
                                                e10 = f(input, k10.toString());
                                            }
                                        } else {
                                            e10 = f(input, "Expected an offset in -18:00..+18:00, got " + input.subSequence(i19, input.length()).toString());
                                        }
                                    }
                                } else if (charAt4 == 'Z' || charAt4 == 'z') {
                                    int i28 = i19 + 1;
                                    if (input.length() == i28) {
                                        c2 = 0;
                                        if (1 <= g8) {
                                        }
                                        e10 = f(input, "Expected a month number in 1..12, got " + g8);
                                    } else {
                                        e10 = f(input, "Extra text after the instant at position " + i28);
                                    }
                                } else {
                                    e10 = f(input, "Expected the UTC offset at position " + i19 + ", got '" + charAt4 + '\'');
                                }
                            }
                        }
                    }
                    e10 = e11;
                    break;
                } else {
                    e10 = f(input, "The input string is too short");
                }
            } else {
                e10 = f(input, "A '+' or '-' sign is required for year numbers longer than 4 digits");
            }
        }
        return e10.b();
    }

    public static final long i(long j10, long j11, c cVar) {
        long j12 = j10 - j11;
        if (((j12 ^ j10) & (~(j12 ^ j11))) >= 0) {
            return za.f.B0(j12, cVar);
        }
        c cVar2 = c.f23221d;
        if (cVar.compareTo(cVar2) >= 0) {
            return C1543a.i(d(j12));
        }
        long g8 = A2.k.g(1L, cVar2, cVar);
        long j13 = (j10 / g8) - (j11 / g8);
        long j14 = (j10 % g8) - (j11 % g8);
        io.sentry.util.g gVar = C1543a.f23213b;
        return C1543a.g(za.f.B0(j13, cVar2), za.f.B0(j14, cVar));
    }

    public static final String j(CharSequence charSequence, int i10) {
        if (charSequence.length() <= i10) {
            return charSequence.toString();
        }
        return charSequence.subSequence(0, i10).toString() + "...";
    }
}
