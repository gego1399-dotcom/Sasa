package r3;

import I3.k;
import com.checkout.components.interfaces.uicustomisation.font.FontFamily;
import com.checkout.components.interfaces.uicustomisation.font.FontWeight;
import h1.AbstractC3530i;
import h1.C3515A;
import h1.C3534m;
import h1.s;
import j0.f;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import t8.AbstractC4862a;
import ug.x0;
import uk.C5005y;
import uk.G;
import uk.Q;
import uk.Z;
import yl.AbstractC5355a;
import yl.m;
import yl.o;

/* renamed from: r3.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4694c {
    public static final m a(Number number, String key, String output) {
        Intrinsics.d(key, "key");
        Intrinsics.d(output, "output");
        return e(-1, "Unexpected special floating-point value " + number + " with key " + key + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) i(output, -1)));
    }

    public static final o b(String str, Number number) {
        return new o("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) i(str, -1)));
    }

    public static final o c(SerialDescriptor serialDescriptor) {
        return new o("Value of type '" + serialDescriptor.h() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + serialDescriptor.l() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final m d(int i10, CharSequence input, String message) {
        Intrinsics.d(message, "message");
        Intrinsics.d(input, "input");
        return e(i10, message + "\nJSON input: " + ((Object) i(input, i10)));
    }

    public static final m e(int i10, String message) {
        Intrinsics.d(message, "message");
        if (i10 >= 0) {
            message = "Unexpected JSON token at offset " + i10 + ": " + message;
        }
        return new m(message);
    }

    public static x0 f(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        return new x0((String) obj, (List) list.get(1));
    }

    public static final void g(AbstractC5355a abstractC5355a, String str) {
        abstractC5355a.q(abstractC5355a.f58595a - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static /* synthetic */ void h(AbstractC5355a abstractC5355a) {
        g(abstractC5355a, "object");
        throw null;
    }

    public static final CharSequence i(CharSequence charSequence, int i10) {
        Intrinsics.d(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i10 != -1) {
                int i11 = i10 - 30;
                int i12 = i10 + 30;
                String str = i11 <= 0 ? "" : ".....";
                String str2 = i12 >= charSequence.length() ? "" : ".....";
                StringBuilder m = f.m(str);
                if (i11 < 0) {
                    i11 = 0;
                }
                int length = charSequence.length();
                if (i12 > length) {
                    i12 = length;
                }
                m.append(charSequence.subSequence(i11, i12).toString());
                m.append(str2);
                return m.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static final Q j(Q q5, k typeTable) {
        Intrinsics.d(q5, "<this>");
        Intrinsics.d(typeTable, "typeTable");
        int i10 = q5.f56083c;
        if ((i10 & 256) == 256) {
            return q5.m;
        }
        if ((i10 & 512) == 512) {
            return typeTable.b(q5.n);
        }
        return null;
    }

    public static final Q k(C5005y c5005y, k typeTable) {
        Intrinsics.d(c5005y, "<this>");
        Intrinsics.d(typeTable, "typeTable");
        int i10 = c5005y.f56424c;
        if ((i10 & 32) == 32) {
            return c5005y.f56431j;
        }
        if ((i10 & 64) == 64) {
            return typeTable.b(c5005y.f56432k);
        }
        return null;
    }

    public static final Q l(C5005y c5005y, k typeTable) {
        Intrinsics.d(c5005y, "<this>");
        Intrinsics.d(typeTable, "typeTable");
        int i10 = c5005y.f56424c;
        if ((i10 & 8) == 8) {
            Q returnType = c5005y.f56428g;
            Intrinsics.c(returnType, "returnType");
            return returnType;
        }
        if ((i10 & 16) == 16) {
            return typeTable.b(c5005y.f56429h);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function");
    }

    public static final Q m(G g8, k typeTable) {
        Intrinsics.d(g8, "<this>");
        Intrinsics.d(typeTable, "typeTable");
        int i10 = g8.f56003c;
        if ((i10 & 8) == 8) {
            Q returnType = g8.f56007g;
            Intrinsics.c(returnType, "returnType");
            return returnType;
        }
        if ((i10 & 16) == 16) {
            return typeTable.b(g8.f56008h);
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean n(k3.k r12, boolean r13) {
        /*
            C2.y r0 = new C2.y
            r1 = 16
            r0.<init>(r1)
            r2 = 1
            r3 = r2
        L9:
            r4 = 8
            r0.J(r4)
            byte[] r5 = r0.f2399a
            r6 = 0
            boolean r5 = r12.l(r5, r6, r4, r2)
            if (r5 != 0) goto L18
            goto L65
        L18:
            long r7 = r0.B()
            int r5 = r0.m()
            r9 = 1
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r9 != 0) goto L35
            byte[] r7 = r0.f2399a
            boolean r7 = r12.l(r7, r4, r4, r2)
            if (r7 != 0) goto L2f
            goto L65
        L2f:
            long r7 = r0.F()
            r9 = r1
            goto L36
        L35:
            r9 = r4
        L36:
            long r9 = (long) r9
            int r11 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r11 >= 0) goto L3c
            goto L65
        L3c:
            long r7 = r7 - r9
            int r7 = (int) r7
            if (r3 == 0) goto L66
            r3 = 1718909296(0x66747970, float:2.8862439E23)
            if (r5 != r3) goto L65
            if (r7 >= r4) goto L48
            goto L65
        L48:
            r3 = 4
            r0.J(r3)
            byte[] r4 = r0.f2399a
            r12.l(r4, r6, r3, r6)
            int r3 = r0.m()
            r4 = 1751476579(0x68656963, float:4.333464E24)
            if (r3 == r4) goto L5b
            goto L65
        L5b:
            if (r13 != 0) goto L5e
            goto L6b
        L5e:
            int r7 = r7 + (-4)
            r12.a(r7, r6)
            r3 = r6
            goto L9
        L65:
            return r6
        L66:
            r4 = 1836086884(0x6d707664, float:4.6512205E27)
            if (r5 != r4) goto L6c
        L6b:
            return r2
        L6c:
            if (r7 == 0) goto L9
            r12.a(r7, r6)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.AbstractC4694c.n(k3.k, boolean):boolean");
    }

    public static final void o(AbstractC5355a abstractC5355a, Number number) {
        AbstractC5355a.r(abstractC5355a, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }

    public static final AbstractC3530i p(FontFamily fontFamily) {
        Intrinsics.d(fontFamily, "<this>");
        if (fontFamily instanceof FontFamily.Default) {
            return AbstractC3530i.f46042a;
        }
        if (fontFamily instanceof FontFamily.Serif) {
            return AbstractC3530i.f46044c;
        }
        if (fontFamily instanceof FontFamily.SansSerif) {
            return AbstractC3530i.f46043b;
        }
        if (fontFamily instanceof FontFamily.Monospace) {
            return AbstractC3530i.f46045d;
        }
        if (fontFamily instanceof FontFamily.Cursive) {
            return AbstractC3530i.f46046e;
        }
        if (!(fontFamily instanceof FontFamily.Custom)) {
            throw new NoWhenBranchMatchedException();
        }
        FontFamily.Custom custom = (FontFamily.Custom) fontFamily;
        int normalFont = custom.getNormalFont();
        s sVar = s.f46066f;
        C3515A g8 = io.sentry.config.a.g(normalFont, sVar, 0, 12);
        Integer normalItalicFont = custom.getNormalItalicFont();
        C3515A g9 = normalItalicFont != null ? io.sentry.config.a.g(normalItalicFont.intValue(), sVar, 1, 8) : null;
        Integer lightFont = custom.getLightFont();
        C3515A g10 = lightFont != null ? io.sentry.config.a.g(lightFont.intValue(), s.f46065e, 0, 12) : null;
        Integer mediumFont = custom.getMediumFont();
        C3515A g11 = mediumFont != null ? io.sentry.config.a.g(mediumFont.intValue(), s.f46067g, 0, 12) : null;
        Integer semiBold = custom.getSemiBold();
        C3515A g12 = semiBold != null ? io.sentry.config.a.g(semiBold.intValue(), s.f46068h, 0, 12) : null;
        Integer boldFont = custom.getBoldFont();
        C3515A g13 = boldFont != null ? io.sentry.config.a.g(boldFont.intValue(), s.f46069i, 0, 12) : null;
        Integer extraBoldFont = custom.getExtraBoldFont();
        return new C3534m(CollectionsKt.Y(g8, g9, g10, g11, g12, g13, extraBoldFont != null ? io.sentry.config.a.g(extraBoldFont.intValue(), s.f46070j, 0, 12) : null));
    }

    public static final s q(FontWeight fontWeight) {
        Intrinsics.d(fontWeight, "<this>");
        switch (AbstractC4862a.f55142a[fontWeight.ordinal()]) {
            case 1:
                s sVar = s.f46062b;
                return s.f46065e;
            case 2:
                s sVar2 = s.f46062b;
                return s.f46066f;
            case 3:
                s sVar3 = s.f46062b;
                return s.f46067g;
            case 4:
                s sVar4 = s.f46062b;
                return s.f46068h;
            case 5:
                s sVar5 = s.f46062b;
                return s.f46069i;
            case 6:
                s sVar6 = s.f46062b;
                return s.f46070j;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final Q r(Z z5, k typeTable) {
        Intrinsics.d(typeTable, "typeTable");
        int i10 = z5.f56160c;
        if ((i10 & 4) == 4) {
            Q type = z5.f56163f;
            Intrinsics.c(type, "type");
            return type;
        }
        if ((i10 & 8) == 8) {
            return typeTable.b(z5.f56164g);
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
    }
}
