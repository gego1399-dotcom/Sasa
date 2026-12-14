package hd;

import com.huawei.hms.framework.common.ContainerUtils;

/* loaded from: classes3.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final Object f46231a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f46232b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f46233c;

    public L(Object obj, Object obj2, Object obj3) {
        this.f46231a = obj;
        this.f46232b = obj2;
        this.f46233c = obj3;
    }

    public final IllegalArgumentException a() {
        StringBuilder sb2 = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f46231a;
        sb2.append(obj);
        sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
        sb2.append(this.f46232b);
        sb2.append(" and ");
        sb2.append(obj);
        sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
        sb2.append(this.f46233c);
        return new IllegalArgumentException(sb2.toString());
    }
}
