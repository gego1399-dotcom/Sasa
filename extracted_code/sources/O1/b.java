package O1;

import g3.t;
import io.sentry.ISpan;
import java.io.File;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11009a;

    public /* synthetic */ b(int i10) {
        this.f11009a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f11009a) {
            case 0:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i10 = 0; i10 < bArr.length; i10++) {
                    byte b7 = bArr[i10];
                    byte b8 = bArr2[i10];
                    if (b7 != b8) {
                        return b7 - b8;
                    }
                }
                return 0;
            case 1:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            case 2:
                Pa.c o22 = (Pa.c) obj2;
                Intrinsics.c(o22, "o2");
                return ((Pa.c) obj).b(o22);
            case 3:
                Pa.c o23 = (Pa.c) obj2;
                Intrinsics.c(o23, "o2");
                return ((Pa.c) obj).b(o23);
            case 4:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 5:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 6:
                return ((t) obj).f45195a - ((t) obj2).f45195a;
            case 7:
                return Float.compare(((t) obj).f45197c, ((t) obj2).f45197c);
            default:
                ISpan iSpan = (ISpan) obj;
                ISpan iSpan2 = (ISpan) obj2;
                if (iSpan == iSpan2) {
                    return 0;
                }
                int compareTo = iSpan.u().compareTo(iSpan2.u());
                return compareTo != 0 ? compareTo : iSpan.r().f49705b.a().compareTo(iSpan2.r().f49705b.a());
        }
    }
}
