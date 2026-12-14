package com.braze.storage;

import A.B;
import com.braze.storage.DataStoreProvider;
import com.braze.support.BrazeLogger;
import f2.C3252b;
import f2.C3255e;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class t extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f25269a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Set f25270b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f25271c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Set set, Map map, Continuation continuation) {
        super(2, continuation);
        this.f25270b = set;
        this.f25271c = map;
    }

    public static final String a(String str) {
        return B.m("Removing key: ", str, " from DataStore.");
    }

    public static final String b(String str, Object obj) {
        return B.B("Unsupported value type for key '", str, "': ", kotlin.jvm.internal.w.f50902a.b(obj.getClass()).v());
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        t tVar = new t(this.f25270b, this.f25271c, continuation);
        tVar.f25269a = obj;
        return tVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((t) create((C3252b) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        C3252b c3252b = (C3252b) this.f25269a;
        for (String str : this.f25270b) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, DataStoreProvider.INSTANCE.getTAG(), BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new b6.m(str, 9), 12, (Object) null);
            c3252b.e(za.f.y0(str));
            c3252b.e(za.f.j0(str));
            c3252b.e(za.f.m0(str));
            c3252b.e(za.f.R(str));
            c3252b.e(za.f.C(str));
            c3252b.e(za.f.w(str));
        }
        for (Map.Entry entry : this.f25271c.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            DataStoreProvider.Companion companion = DataStoreProvider.INSTANCE;
            BrazeLogger.brazelog$default(brazeLogger, companion.getTAG(), BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new b6.g(1, str2, value), 12, (Object) null);
            if (value instanceof String) {
                C3255e y02 = za.f.y0(str2);
                c3252b.getClass();
                c3252b.g(y02, value);
            } else if (value instanceof Integer) {
                C3255e j02 = za.f.j0(str2);
                c3252b.getClass();
                c3252b.g(j02, value);
            } else if (value instanceof Long) {
                C3255e m02 = za.f.m0(str2);
                c3252b.getClass();
                c3252b.g(m02, value);
            } else if (value instanceof Float) {
                C3255e R5 = za.f.R(str2);
                c3252b.getClass();
                c3252b.g(R5, value);
            } else if (value instanceof Double) {
                C3255e C9 = za.f.C(str2);
                c3252b.getClass();
                c3252b.g(C9, value);
            } else if (value instanceof Boolean) {
                C3255e w6 = za.f.w(str2);
                c3252b.getClass();
                c3252b.g(w6, value);
            } else {
                BrazeLogger.brazelog$default(brazeLogger, companion.getTAG(), BrazeLogger.Priority.f25326E, (Throwable) null, false, (Function0) new b6.g(2, str2, value), 12, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final String a(String str, Object obj) {
        return "Adding/updating key: " + str + " with value: " + obj + " in DataStore.";
    }
}
