package com.oppwa.mobile.connect.provider.parser;

import Ag.a;
import Ag.c;
import Cg.b;
import com.google.gson.i;
import com.google.gson.r;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;

/* loaded from: classes4.dex */
public abstract class AbstractResponseParser<T, S> implements ResponseParser<T> {

    /* renamed from: a, reason: collision with root package name */
    private final i f39873a = new i();

    /* renamed from: b, reason: collision with root package name */
    private final Type f39874b = (Type) Optional.ofNullable(a(getClass())).orElseThrow(new c(3));

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException a() {
        return new IllegalStateException("Fail to resolve the actual response type");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r b() {
        return new r("Got null response from Json");
    }

    public abstract T a(S s6);

    @Override // com.oppwa.mobile.connect.provider.parser.ResponseParser
    public T parse(String str) throws r {
        return (T) Optional.ofNullable(this.f39873a.d(str, this.f39874b)).map(new b(this, 1)).orElseThrow(new c(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Type a(Class<?> cls) {
        return cls.getGenericSuperclass() instanceof ParameterizedType ? (Type) Optional.ofNullable((ParameterizedType) cls.getGenericSuperclass()).map(new a(2)).filter(new Cg.a(0)).map(new a(3)).orElse(null) : (Type) Optional.ofNullable(cls.getSuperclass()).map(new b(this, 0)).orElse(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Type b(Type[] typeArr) {
        return typeArr[1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(Type[] typeArr) {
        return typeArr.length == 2;
    }
}
