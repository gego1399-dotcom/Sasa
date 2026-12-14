package bk;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o;
import kotlin.collections.y;

/* renamed from: bk.n, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC1542n {
    CLASS(true),
    ANNOTATION_CLASS(true),
    TYPE_PARAMETER(false),
    PROPERTY(true),
    FIELD(true),
    LOCAL_VARIABLE(true),
    VALUE_PARAMETER(true),
    CONSTRUCTOR(true),
    FUNCTION(true),
    PROPERTY_GETTER(true),
    PROPERTY_SETTER(true),
    TYPE(false),
    /* JADX INFO: Fake field, exist only in values array */
    EXPRESSION(false),
    FILE(false),
    /* JADX INFO: Fake field, exist only in values array */
    TYPEALIAS(false),
    /* JADX INFO: Fake field, exist only in values array */
    PROPERTY_PARAMETER(false),
    /* JADX INFO: Fake field, exist only in values array */
    STAR_PROJECTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    PROPERTY_PARAMETER(false),
    CLASS_ONLY(false),
    OBJECT(false),
    STANDALONE_OBJECT(false),
    COMPANION_OBJECT(false),
    INTERFACE(false),
    ENUM_CLASS(false),
    ENUM_ENTRY(false),
    LOCAL_CLASS(false),
    /* JADX INFO: Fake field, exist only in values array */
    LOCAL_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY_WITH_BACKING_FIELD(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY_WITH_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY_WITH_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE(false),
    /* JADX INFO: Fake field, exist only in values array */
    BACKING_FIELD(true),
    /* JADX INFO: Fake field, exist only in values array */
    INITIALIZER(false),
    /* JADX INFO: Fake field, exist only in values array */
    DESTRUCTURING_DECLARATION(false),
    /* JADX INFO: Fake field, exist only in values array */
    LAMBDA_EXPRESSION(false),
    /* JADX INFO: Fake field, exist only in values array */
    ANONYMOUS_FUNCTION(false),
    /* JADX INFO: Fake field, exist only in values array */
    OBJECT_LITERAL(false);


    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f23192b = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f23212a;

    static {
        for (EnumC1542n enumC1542n : values()) {
            f23192b.put(enumC1542n.name(), enumC1542n);
        }
        EnumC1542n[] values = values();
        ArrayList arrayList = new ArrayList();
        for (EnumC1542n enumC1542n2 : values) {
            if (enumC1542n2.f23212a) {
                arrayList.add(enumC1542n2);
            }
        }
        CollectionsKt.K0(arrayList);
        ArraysKt.o0(values());
        EnumC1542n enumC1542n3 = ANNOTATION_CLASS;
        EnumC1542n enumC1542n4 = CLASS;
        CollectionsKt.listOf(enumC1542n3, enumC1542n4);
        CollectionsKt.listOf(LOCAL_CLASS, enumC1542n4);
        CollectionsKt.listOf(CLASS_ONLY, enumC1542n4);
        EnumC1542n enumC1542n5 = COMPANION_OBJECT;
        EnumC1542n enumC1542n6 = OBJECT;
        CollectionsKt.listOf(enumC1542n5, enumC1542n6, enumC1542n4);
        CollectionsKt.listOf(STANDALONE_OBJECT, enumC1542n6, enumC1542n4);
        CollectionsKt.listOf(INTERFACE, enumC1542n4);
        CollectionsKt.listOf(ENUM_CLASS, enumC1542n4);
        EnumC1542n enumC1542n7 = ENUM_ENTRY;
        EnumC1542n enumC1542n8 = PROPERTY;
        EnumC1542n enumC1542n9 = FIELD;
        CollectionsKt.listOf(enumC1542n7, enumC1542n8, enumC1542n9);
        EnumC1542n enumC1542n10 = PROPERTY_SETTER;
        o.h(enumC1542n10);
        EnumC1542n enumC1542n11 = PROPERTY_GETTER;
        o.h(enumC1542n11);
        o.h(FUNCTION);
        EnumC1542n enumC1542n12 = FILE;
        o.h(enumC1542n12);
        EnumC1532d enumC1532d = EnumC1532d.CONSTRUCTOR_PARAMETER;
        EnumC1542n enumC1542n13 = VALUE_PARAMETER;
        y.q(new Pair(enumC1532d, enumC1542n13), new Pair(EnumC1532d.FIELD, enumC1542n9), new Pair(EnumC1532d.PROPERTY, enumC1542n8), new Pair(EnumC1532d.FILE, enumC1542n12), new Pair(EnumC1532d.PROPERTY_GETTER, enumC1542n11), new Pair(EnumC1532d.PROPERTY_SETTER, enumC1542n10), new Pair(EnumC1532d.RECEIVER, enumC1542n13), new Pair(EnumC1532d.SETTER_PARAMETER, enumC1542n13), new Pair(EnumC1532d.PROPERTY_DELEGATE_FIELD, enumC1542n9));
    }

    EnumC1542n(boolean z5) {
        this.f23212a = z5;
    }
}
