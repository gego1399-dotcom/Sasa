package y3;

import C2.P;
import P4.y;
import Rh.C;
import androidx.room.I;
import hd.J;
import hd.l0;
import java.util.ArrayList;
import java.util.Objects;
import z2.C5372A;

/* renamed from: y3.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5305o extends AbstractC5300j {

    /* renamed from: b, reason: collision with root package name */
    public final String f58236b;

    /* renamed from: c, reason: collision with root package name */
    public final J f58237c;

    public C5305o(String str, String str2, l0 l0Var) {
        super(str);
        y.k(!l0Var.isEmpty());
        this.f58236b = str2;
        J D10 = J.D(l0Var);
        this.f58237c = D10;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // z2.InterfaceC5374C
    public final void b(C5372A c5372a) {
        char c2;
        String str = this.f58224a;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c2 = '\n';
                    break;
                }
                c2 = 65535;
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c2 = 11;
                    break;
                }
                c2 = 65535;
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c2 = '\f';
                    break;
                }
                c2 = 65535;
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c2 = '\r';
                    break;
                }
                c2 = 65535;
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c2 = 14;
                    break;
                }
                c2 = 65535;
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c2 = 15;
                    break;
                }
                c2 = 65535;
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c2 = 16;
                    break;
                }
                c2 = 65535;
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c2 = 17;
                    break;
                }
                c2 = 65535;
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c2 = 18;
                    break;
                }
                c2 = 65535;
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c2 = 19;
                    break;
                }
                c2 = 65535;
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c2 = 20;
                    break;
                }
                c2 = 65535;
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c2 = 21;
                    break;
                }
                c2 = 65535;
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c2 = 22;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        J j10 = this.f58237c;
        try {
            switch (c2) {
                case 0:
                case '\n':
                    c5372a.f58714c = (CharSequence) j10.get(0);
                    break;
                case 1:
                case 11:
                    c5372a.f58728s = (CharSequence) j10.get(0);
                    break;
                case 2:
                case '\r':
                    String str2 = (String) j10.get(0);
                    int parseInt = Integer.parseInt(str2.substring(2, 4));
                    int parseInt2 = Integer.parseInt(str2.substring(0, 2));
                    c5372a.m = Integer.valueOf(parseInt);
                    c5372a.n = Integer.valueOf(parseInt2);
                    break;
                case 3:
                case 18:
                    c5372a.f58713b = (CharSequence) j10.get(0);
                    break;
                case 4:
                case 19:
                    c5372a.f58715d = (CharSequence) j10.get(0);
                    break;
                case 5:
                case 20:
                    c5372a.f58729t = (CharSequence) j10.get(0);
                    break;
                case 6:
                case 21:
                    String str3 = (String) j10.get(0);
                    String str4 = P.f2293a;
                    String[] split = str3.split("/", -1);
                    int parseInt3 = Integer.parseInt(split[0]);
                    Integer valueOf = split.length > 1 ? Integer.valueOf(Integer.parseInt(split[1])) : null;
                    c5372a.f58719h = Integer.valueOf(parseInt3);
                    c5372a.f58720i = valueOf;
                    break;
                case 7:
                case 17:
                    c5372a.f58712a = (CharSequence) j10.get(0);
                    break;
                case '\b':
                case 16:
                    c5372a.f58727r = (CharSequence) j10.get(0);
                    break;
                case '\t':
                case 22:
                    c5372a.f58723l = Integer.valueOf(Integer.parseInt((String) j10.get(0)));
                    break;
                case '\f':
                    Integer T12 = I.T1((String) j10.get(0));
                    if (T12 != null) {
                        String a2 = AbstractC5301k.a(T12.intValue());
                        if (a2 != null) {
                            c5372a.f58731w = a2;
                            break;
                        }
                    } else {
                        c5372a.f58731w = (CharSequence) j10.get(0);
                        break;
                    }
                    break;
                case 14:
                    ArrayList d7 = d((String) j10.get(0));
                    int size = d7.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                c5372a.n = (Integer) d7.get(2);
                            }
                        }
                        c5372a.m = (Integer) d7.get(1);
                    }
                    c5372a.f58723l = (Integer) d7.get(0);
                    break;
                case 15:
                    ArrayList d8 = d((String) j10.get(0));
                    int size2 = d8.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                c5372a.f58726q = (Integer) d8.get(2);
                            }
                        }
                        c5372a.f58725p = (Integer) d8.get(1);
                    }
                    c5372a.f58724o = (Integer) d8.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5305o.class == obj.getClass()) {
            C5305o c5305o = (C5305o) obj;
            if (Objects.equals(this.f58224a, c5305o.f58224a) && Objects.equals(this.f58236b, c5305o.f58236b) && this.f58237c.equals(c5305o.f58237c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int e10 = C.e(527, 31, this.f58224a);
        String str = this.f58236b;
        return this.f58237c.hashCode() + ((e10 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // y3.AbstractC5300j
    public final String toString() {
        return this.f58224a + ": description=" + this.f58236b + ": values=" + this.f58237c;
    }
}
