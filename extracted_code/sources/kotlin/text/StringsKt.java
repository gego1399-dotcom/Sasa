package kotlin.text;

import Rh.C;
import al.t;
import androidx.room.I;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"kotlin/text/StringsKt__AppendableKt", "kotlin/text/StringsKt__IndentKt", "kotlin/text/StringsKt__RegexExtensionsJVMKt", "kotlin/text/StringsKt__RegexExtensionsKt", "kotlin/text/StringsKt__StringBuilderJVMKt", "kotlin/text/StringsKt__StringBuilderKt", "kotlin/text/StringsKt__StringNumberConversionsJVMKt", "kotlin/text/StringsKt__StringNumberConversionsKt", "kotlin/text/StringsKt__StringsJVMKt", "kotlin/text/StringsKt__StringsKt", "kotlin/text/StringsKt___StringsJvmKt", "kotlin/text/StringsKt___StringsKt"}, k = 4, mv = {2, 3, 0}, xi = 49)
/* loaded from: classes.dex */
public final class StringsKt extends StringsKt__StringsKt {
    private StringsKt() {
        super(21);
    }

    public static boolean A1(String str, char c2) {
        Intrinsics.d(str, "<this>");
        return str.length() > 0 && I.V0(str.charAt(C1(str)), c2, false);
    }

    public static char B1(String str) {
        Intrinsics.d(str, "<this>");
        if (str.length() != 0) {
            return str.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static int C1(CharSequence charSequence) {
        Intrinsics.d(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static int D1(CharSequence charSequence, char c2, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        Intrinsics.d(charSequence, "<this>");
        return !(charSequence instanceof String) ? StringsKt__StringsKt.s1(charSequence, new char[]{c2}, i10, false) : ((String) charSequence).indexOf(c2, i10);
    }

    public static /* synthetic */ int E1(CharSequence charSequence, String str, int i10, boolean z5, int i11) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z5 = false;
        }
        return StringsKt__StringsKt.q1(charSequence, str, i10, z5);
    }

    public static boolean G1(CharSequence charSequence) {
        Intrinsics.d(charSequence, "<this>");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!I.o1(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static char H1(CharSequence charSequence) {
        Intrinsics.d(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(C1(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static int I1(int i10, String str, String string) {
        int C12 = (i10 & 2) != 0 ? C1(str) : 0;
        Intrinsics.d(str, "<this>");
        Intrinsics.d(string, "string");
        return str.lastIndexOf(string, C12);
    }

    public static int J1(CharSequence charSequence, char c2, int i10, int i11) {
        if ((i11 & 2) != 0) {
            i10 = C1(charSequence);
        }
        Intrinsics.d(charSequence, "<this>");
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(c2, i10);
        }
        char[] cArr = {c2};
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(ArraysKt.W(cArr), i10);
        }
        int C12 = C1(charSequence);
        if (i10 > C12) {
            i10 = C12;
        }
        while (-1 < i10) {
            if (I.V0(cArr[0], charSequence.charAt(i10), false)) {
                return i10;
            }
            i10--;
        }
        return -1;
    }

    public static String L1(int i10, String str) {
        CharSequence charSequence;
        Intrinsics.d(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C.j(i10, "Desired length ", " is less than zero."));
        }
        if (i10 <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb2 = new StringBuilder(i10);
            sb2.append((CharSequence) str);
            int length = i10 - str.length();
            int i11 = 1;
            if (1 <= length) {
                while (true) {
                    sb2.append(' ');
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                }
            }
            charSequence = sb2;
        }
        return charSequence.toString();
    }

    public static String M1(int i10, String str) {
        CharSequence charSequence;
        Intrinsics.d(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C.j(i10, "Desired length ", " is less than zero."));
        }
        if (i10 <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb2 = new StringBuilder(i10);
            int length = i10 - str.length();
            int i11 = 1;
            if (1 <= length) {
                while (true) {
                    sb2.append('0');
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                }
            }
            sb2.append((CharSequence) str);
            charSequence = sb2;
        }
        return charSequence.toString();
    }

    public static String N1(String str, String prefix) {
        Intrinsics.d(str, "<this>");
        Intrinsics.d(prefix, "prefix");
        if (!T1(str, prefix, false)) {
            return str;
        }
        String substring = str.substring(prefix.length());
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static String O1(String str, String suffix) {
        Intrinsics.d(str, "<this>");
        Intrinsics.d(suffix, "suffix");
        if (!z1(str, suffix)) {
            return str;
        }
        String substring = str.substring(0, str.length() - suffix.length());
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static StringBuilder P1(CharSequence charSequence, int i10, int i11, CharSequence replacement) {
        Intrinsics.d(charSequence, "<this>");
        Intrinsics.d(replacement, "replacement");
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(j0.f.e(i11, i10, "End index (", ") is less than start index (", ")."));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence, 0, i10);
        sb2.append(replacement);
        sb2.append(charSequence, i11, charSequence.length());
        return sb2;
    }

    public static List Q1(CharSequence charSequence, String[] strArr, int i10, int i11) {
        int collectionSizeOrDefault;
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        Intrinsics.d(charSequence, "<this>");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return StringsKt__StringsKt.v1(i10, charSequence, str);
            }
        }
        StringsKt__StringsKt.u1(i10);
        t tVar = new t(0, new c(charSequence, i10, new q(1, ArraysKt.o(strArr))));
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(tVar, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = tVar.iterator();
        while (it.hasNext()) {
            Qj.g range = (Qj.g) it.next();
            Intrinsics.d(range, "range");
            arrayList.add(charSequence.subSequence(range.f12957a, range.f12958b + 1).toString());
        }
        return arrayList;
    }

    public static List R1(String str, char[] cArr) {
        int collectionSizeOrDefault;
        Intrinsics.d(str, "<this>");
        if (cArr.length == 1) {
            return StringsKt__StringsKt.v1(0, str, String.valueOf(cArr[0]));
        }
        StringsKt__StringsKt.u1(0);
        t tVar = new t(0, new c(str, 0, new q(0, cArr)));
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(tVar, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = tVar.iterator();
        while (it.hasNext()) {
            Qj.g range = (Qj.g) it.next();
            Intrinsics.d(range, "range");
            arrayList.add(str.subSequence(range.f12957a, range.f12958b + 1).toString());
        }
        return arrayList;
    }

    public static boolean S1(int i10, String str) {
        return StringsKt__StringsKt.t1(str, i10, "boundary=", 0, 9, true);
    }

    public static boolean T1(CharSequence charSequence, CharSequence prefix, boolean z5) {
        Intrinsics.d(charSequence, "<this>");
        Intrinsics.d(prefix, "prefix");
        return (!z5 && (charSequence instanceof String) && (prefix instanceof String)) ? p.m1((String) charSequence, (String) prefix, false) : StringsKt__StringsKt.t1(charSequence, 0, prefix, 0, prefix.length(), z5);
    }

    public static boolean U1(String str, char c2) {
        Intrinsics.d(str, "<this>");
        return str.length() > 0 && I.V0(str.charAt(0), c2, false);
    }

    public static String V1(Qj.g gVar, String str) {
        Intrinsics.d(str, "<this>");
        String substring = str.substring(gVar.f12957a, gVar.f12958b + 1);
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static String W1(char c2, String str, String str2) {
        Intrinsics.d(str, "<this>");
        int D12 = D1(str, c2, 0, 6);
        if (D12 == -1) {
            return str2;
        }
        String substring = str.substring(D12 + 1, str.length());
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static String X1(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.d(str, "<this>");
        Intrinsics.d(delimiter, "delimiter");
        Intrinsics.d(missingDelimiterValue, "missingDelimiterValue");
        int E12 = E1(str, delimiter, 0, false, 6);
        if (E12 == -1) {
            return missingDelimiterValue;
        }
        String substring = str.substring(delimiter.length() + E12, str.length());
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static String Y1(char c2, String str, String missingDelimiterValue) {
        Intrinsics.d(str, "<this>");
        Intrinsics.d(missingDelimiterValue, "missingDelimiterValue");
        int J1 = J1(str, c2, 0, 6);
        if (J1 == -1) {
            return missingDelimiterValue;
        }
        String substring = str.substring(J1 + 1, str.length());
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static String Z1(String missingDelimiterValue, char c2) {
        Intrinsics.d(missingDelimiterValue, "<this>");
        Intrinsics.d(missingDelimiterValue, "missingDelimiterValue");
        int D12 = D1(missingDelimiterValue, c2, 0, 6);
        if (D12 == -1) {
            return missingDelimiterValue;
        }
        String substring = missingDelimiterValue.substring(0, D12);
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static String a2(String missingDelimiterValue, String str) {
        Intrinsics.d(missingDelimiterValue, "<this>");
        Intrinsics.d(missingDelimiterValue, "missingDelimiterValue");
        int E12 = E1(missingDelimiterValue, str, 0, false, 6);
        if (E12 == -1) {
            return missingDelimiterValue;
        }
        String substring = missingDelimiterValue.substring(0, E12);
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static String b2(String str, String str2) {
        Intrinsics.d(str, "<this>");
        int I12 = I1(6, str, ".");
        if (I12 == -1) {
            return str2;
        }
        String substring = str.substring(0, I12);
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static String c2(String missingDelimiterValue, char c2) {
        Intrinsics.d(missingDelimiterValue, "<this>");
        Intrinsics.d(missingDelimiterValue, "missingDelimiterValue");
        int J1 = J1(missingDelimiterValue, c2, 0, 6);
        if (J1 == -1) {
            return missingDelimiterValue;
        }
        String substring = missingDelimiterValue.substring(0, J1);
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static String d2(int i10, String str) {
        Intrinsics.d(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C.j(i10, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i10 > length) {
            i10 = length;
        }
        String substring = str.substring(0, i10);
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static String e2(int i10, String str) {
        Intrinsics.d(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C.j(i10, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i10 > length) {
            i10 = length;
        }
        String substring = str.substring(length - i10);
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static Boolean f2(String str) {
        Intrinsics.d(str, "<this>");
        if (Intrinsics.areEqual(str, "true")) {
            return Boolean.TRUE;
        }
        if (Intrinsics.areEqual(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static CharSequence g2(CharSequence charSequence) {
        Intrinsics.d(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z5 = false;
        while (i10 <= length) {
            boolean o12 = I.o1(charSequence.charAt(!z5 ? i10 : length));
            if (z5) {
                if (!o12) {
                    break;
                }
                length--;
            } else if (o12) {
                i10++;
            } else {
                z5 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    public static String h2(String str, char... cArr) {
        int length = str.length() - 1;
        int i10 = 0;
        boolean z5 = false;
        while (i10 <= length) {
            boolean q5 = ArraysKt.q(cArr, str.charAt(!z5 ? i10 : length));
            if (z5) {
                if (!q5) {
                    break;
                }
                length--;
            } else if (q5) {
                i10++;
            } else {
                z5 = true;
            }
        }
        return str.subSequence(i10, length + 1).toString();
    }

    public static CharSequence i2(String str) {
        Intrinsics.d(str, "<this>");
        int length = str.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i10 = length - 1;
            if (!I.o1(str.charAt(length))) {
                return str.subSequence(0, length + 1);
            }
            if (i10 < 0) {
                return "";
            }
            length = i10;
        }
    }

    public static CharSequence j2(String str) {
        Intrinsics.d(str, "<this>");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!I.o1(str.charAt(i10))) {
                return str.subSequence(i10, str.length());
            }
        }
        return "";
    }

    public static boolean w1(CharSequence charSequence, CharSequence other, boolean z5) {
        Intrinsics.d(charSequence, "<this>");
        Intrinsics.d(other, "other");
        if (other instanceof String) {
            if (E1(charSequence, (String) other, 0, z5, 2) >= 0) {
                return true;
            }
        } else if (StringsKt__StringsKt.r1(charSequence, other, 0, charSequence.length(), z5, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean x1(CharSequence charSequence, char c2) {
        Intrinsics.d(charSequence, "<this>");
        return D1(charSequence, c2, 0, 2) >= 0;
    }

    public static String y1(int i10, String str) {
        Intrinsics.d(str, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(C.j(i10, "Requested character count ", " is less than zero.").toString());
        }
        int length = str.length();
        if (i10 > length) {
            i10 = length;
        }
        String substring = str.substring(i10);
        Intrinsics.c(substring, "substring(...)");
        return substring;
    }

    public static boolean z1(CharSequence charSequence, CharSequence suffix) {
        Intrinsics.d(charSequence, "<this>");
        Intrinsics.d(suffix, "suffix");
        return ((charSequence instanceof String) && (suffix instanceof String)) ? p.d1((String) charSequence, (String) suffix, false) : StringsKt__StringsKt.t1(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), false);
    }
}
