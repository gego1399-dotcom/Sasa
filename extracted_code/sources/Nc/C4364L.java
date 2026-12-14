package nc;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzbh;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: nc.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4364L {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReference f52376b = new AtomicReference();

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicReference f52377c = new AtomicReference();

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicReference f52378d = new AtomicReference();

    /* renamed from: a, reason: collision with root package name */
    public final C4426y0 f52379a;

    public C4364L(C4426y0 c4426y0) {
        this.f52379a = c4426y0;
    }

    public static final String g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        Preconditions.checkNotNull(strArr);
        Preconditions.checkNotNull(strArr2);
        Preconditions.checkNotNull(atomicReference);
        Preconditions.checkArgument(strArr.length == strArr2.length);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (Objects.equals(str, strArr[i10])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i10];
                        if (str2 == null) {
                            str2 = strArr2[i10] + "(" + strArr[i10] + ")";
                            strArr3[i10] = str2;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public final String a(String str) {
        if (str == null) {
            return null;
        }
        return !this.f52379a.a() ? str : g(str, AbstractC4418u0.f52851f, AbstractC4418u0.f52846a, f52376b);
    }

    public final String b(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f52379a.a()) {
            return str;
        }
        return g(str, AbstractC4420v0.f52868b, AbstractC4420v0.f52867a, f52377c);
    }

    public final String c(String str) {
        if (str == null) {
            return null;
        }
        return !this.f52379a.a() ? str : str.startsWith("_exp_") ? A.B.m("experiment_id(", str, ")") : g(str, AbstractC4418u0.f52854i, AbstractC4418u0.f52853h, f52378d);
    }

    public final String d(zzbh zzbhVar) {
        C4426y0 c4426y0 = this.f52379a;
        if (!c4426y0.a()) {
            return zzbhVar.toString();
        }
        StringBuilder sb2 = new StringBuilder("origin=");
        sb2.append(zzbhVar.f30823c);
        sb2.append(",name=");
        sb2.append(a(zzbhVar.f30821a));
        sb2.append(",params=");
        zzbf zzbfVar = zzbhVar.f30822b;
        sb2.append(zzbfVar == null ? null : !c4426y0.a() ? zzbfVar.f30820a.toString() : e(zzbfVar.x0()));
        return sb2.toString();
    }

    public final String e(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        if (!this.f52379a.a()) {
            return bundle.toString();
        }
        StringBuilder m = j0.f.m("Bundle[{");
        for (String str : bundle.keySet()) {
            if (m.length() != 8) {
                m.append(", ");
            }
            m.append(b(str));
            m.append(ContainerUtils.KEY_VALUE_DELIMITER);
            Object obj = bundle.get(str);
            m.append(obj instanceof Bundle ? f(new Object[]{obj}) : obj instanceof Object[] ? f((Object[]) obj) : obj instanceof ArrayList ? f(((ArrayList) obj).toArray()) : String.valueOf(obj));
        }
        m.append("}]");
        return m.toString();
    }

    public final String f(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder m = j0.f.m("[");
        for (Object obj : objArr) {
            String e10 = obj instanceof Bundle ? e((Bundle) obj) : String.valueOf(obj);
            if (e10 != null) {
                if (m.length() != 1) {
                    m.append(", ");
                }
                m.append(e10);
            }
        }
        m.append("]");
        return m.toString();
    }
}
