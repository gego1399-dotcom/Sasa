package Nk;

import Ak.C0113j;
import Ak.C0119p;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;
import vk.AbstractC5071b;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class a extends Lk.a {
    public static final a m;

    static {
        C0113j c0113j = new C0113j();
        AbstractC5071b.a(c0113j);
        C0119p packageFqName = AbstractC5071b.f56878a;
        Intrinsics.c(packageFqName, "packageFqName");
        C0119p constructorAnnotation = AbstractC5071b.f56880c;
        Intrinsics.c(constructorAnnotation, "constructorAnnotation");
        C0119p classAnnotation = AbstractC5071b.f56879b;
        Intrinsics.c(classAnnotation, "classAnnotation");
        C0119p functionAnnotation = AbstractC5071b.f56881d;
        Intrinsics.c(functionAnnotation, "functionAnnotation");
        C0119p propertyAnnotation = AbstractC5071b.f56882e;
        Intrinsics.c(propertyAnnotation, "propertyAnnotation");
        C0119p propertyGetterAnnotation = AbstractC5071b.f56883f;
        Intrinsics.c(propertyGetterAnnotation, "propertyGetterAnnotation");
        C0119p propertySetterAnnotation = AbstractC5071b.f56884g;
        Intrinsics.c(propertySetterAnnotation, "propertySetterAnnotation");
        C0119p enumEntryAnnotation = AbstractC5071b.f56886i;
        Intrinsics.c(enumEntryAnnotation, "enumEntryAnnotation");
        C0119p compileTimeValue = AbstractC5071b.f56885h;
        Intrinsics.c(compileTimeValue, "compileTimeValue");
        C0119p parameterAnnotation = AbstractC5071b.f56887j;
        Intrinsics.c(parameterAnnotation, "parameterAnnotation");
        C0119p typeAnnotation = AbstractC5071b.f56888k;
        Intrinsics.c(typeAnnotation, "typeAnnotation");
        C0119p typeParameterAnnotation = AbstractC5071b.f56889l;
        Intrinsics.c(typeParameterAnnotation, "typeParameterAnnotation");
        m = new a(c0113j, packageFqName, constructorAnnotation, classAnnotation, functionAnnotation, propertyAnnotation, propertyGetterAnnotation, propertySetterAnnotation, enumEntryAnnotation, compileTimeValue, parameterAnnotation, typeAnnotation, typeParameterAnnotation);
    }

    public static String a(C5432c fqName) {
        String b7;
        Intrinsics.d(fqName, "fqName");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(p.j1(fqName.b(), '.', '/'));
        sb2.append('/');
        if (fqName.d()) {
            b7 = "default-package";
        } else {
            b7 = fqName.f().b();
            Intrinsics.c(b7, "fqName.shortName().asString()");
        }
        sb2.append(b7.concat(".kotlin_builtins"));
        return sb2.toString();
    }
}
