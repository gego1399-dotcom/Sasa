package Qk;

import bk.InterfaceC1536h;
import com.huawei.hms.flutter.map.constants.Param;
import h1.AbstractC3533l;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class X {

    /* renamed from: a, reason: collision with root package name */
    public static final W f13014a = new W();

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public InterfaceC1536h c(InterfaceC1536h annotations) {
        Intrinsics.d(annotations, "annotations");
        return annotations;
    }

    public abstract U d(AbstractC0744z abstractC0744z);

    public boolean e() {
        return this instanceof W;
    }

    public AbstractC0744z f(int i10, AbstractC0744z topLevelType) {
        Intrinsics.d(topLevelType, "topLevelType");
        AbstractC3533l.p(i10, Param.POSITION);
        return topLevelType;
    }
}
