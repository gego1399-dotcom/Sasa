package tk;

import fk.C3317a;
import java.util.HashMap;
import jk.AbstractC3960B;
import sk.l;
import sk.n;
import zk.C5431b;
import zk.C5432c;

/* renamed from: tk.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4893e implements n {

    /* renamed from: i, reason: collision with root package name */
    public static final boolean f55262i = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));

    /* renamed from: j, reason: collision with root package name */
    public static final HashMap f55263j;

    /* renamed from: a, reason: collision with root package name */
    public int[] f55264a;

    /* renamed from: b, reason: collision with root package name */
    public String f55265b;

    /* renamed from: c, reason: collision with root package name */
    public int f55266c;

    /* renamed from: d, reason: collision with root package name */
    public String[] f55267d;

    /* renamed from: e, reason: collision with root package name */
    public String[] f55268e;

    /* renamed from: f, reason: collision with root package name */
    public String[] f55269f;

    /* renamed from: g, reason: collision with root package name */
    public EnumC4889a f55270g;

    /* renamed from: h, reason: collision with root package name */
    public String[] f55271h;

    static {
        HashMap hashMap = new HashMap();
        f55263j = hashMap;
        hashMap.put(C5431b.j(new C5432c("kotlin.jvm.internal.KotlinClass")), EnumC4889a.CLASS);
        hashMap.put(C5431b.j(new C5432c("kotlin.jvm.internal.KotlinFileFacade")), EnumC4889a.FILE_FACADE);
        hashMap.put(C5431b.j(new C5432c("kotlin.jvm.internal.KotlinMultifileClass")), EnumC4889a.MULTIFILE_CLASS);
        hashMap.put(C5431b.j(new C5432c("kotlin.jvm.internal.KotlinMultifileClassPart")), EnumC4889a.MULTIFILE_CLASS_PART);
        hashMap.put(C5431b.j(new C5432c("kotlin.jvm.internal.KotlinSyntheticClass")), EnumC4889a.SYNTHETIC_CLASS);
    }

    @Override // sk.n
    public final l s(C5431b c5431b, C3317a c3317a) {
        EnumC4889a enumC4889a;
        C5432c b7 = c5431b.b();
        if (b7.equals(AbstractC3960B.f50157a)) {
            return new C4891c(this, 0);
        }
        if (b7.equals(AbstractC3960B.f50169o)) {
            return new C4891c(this, 1);
        }
        if (f55262i || this.f55270g != null || (enumC4889a = (EnumC4889a) f55263j.get(c5431b)) == null) {
            return null;
        }
        this.f55270g = enumC4889a;
        return new C4891c(this, 2);
    }
}
