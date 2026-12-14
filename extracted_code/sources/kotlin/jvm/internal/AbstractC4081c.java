package kotlin.jvm.internal;

import Rj.D;
import Rj.InterfaceC0847c;
import Rj.InterfaceC0850f;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

/* renamed from: kotlin.jvm.internal.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4081c implements InterfaceC0847c, Serializable {
    public static final Object NO_RECEIVER = C4080b.f50893a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient InterfaceC0847c reflected;
    private final String signature;

    public AbstractC4081c(Object obj, Class cls, String str, String str2, boolean z5) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z5;
    }

    @Override // Rj.InterfaceC0847c
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // Rj.InterfaceC0847c
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public InterfaceC0847c compute() {
        InterfaceC0847c interfaceC0847c = this.reflected;
        if (interfaceC0847c != null) {
            return interfaceC0847c;
        }
        InterfaceC0847c computeReflected = computeReflected();
        this.reflected = computeReflected;
        return computeReflected;
    }

    public abstract InterfaceC0847c computeReflected();

    @Override // Rj.InterfaceC0846b
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // Rj.InterfaceC0847c
    public String getName() {
        return this.name;
    }

    public InterfaceC0850f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? w.f50902a.c("", cls) : w.f50902a.b(cls);
    }

    @Override // Rj.InterfaceC0847c
    public List<Rj.o> getParameters() {
        return getReflected().getParameters();
    }

    public abstract InterfaceC0847c getReflected();

    @Override // Rj.InterfaceC0847c
    public Rj.y getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // Rj.InterfaceC0847c
    public List<Rj.z> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // Rj.InterfaceC0847c
    public D getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // Rj.InterfaceC0847c
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // Rj.InterfaceC0847c
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // Rj.InterfaceC0847c
    public boolean isOpen() {
        return getReflected().isOpen();
    }
}
