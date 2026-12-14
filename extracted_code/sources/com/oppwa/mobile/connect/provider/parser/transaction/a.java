package com.oppwa.mobile.connect.provider.parser.transaction;

import com.google.gson.r;
import com.oppwa.mobile.connect.provider.Transaction;
import com.oppwa.mobile.connect.provider.model.response.transaction.TransactionResponse;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;

/* loaded from: classes4.dex */
abstract class a<T extends TransactionResponse> implements TransactionResponseParser {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.gson.i f39876a = new com.google.gson.i();

    /* renamed from: b, reason: collision with root package name */
    private final Type f39877b = (Type) Optional.ofNullable(a(getClass())).orElseThrow(new i());

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalStateException a() {
        return new IllegalStateException("Fail to resolve the response type");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Type b(Type[] typeArr) {
        return typeArr[0];
    }

    public abstract void a(T t9, Transaction transaction);

    @Override // com.oppwa.mobile.connect.provider.parser.transaction.TransactionResponseParser
    public void parse(String str, Transaction transaction) throws r {
        Optional.ofNullable((TransactionResponse) this.f39876a.d(str, this.f39877b)).ifPresent(new m(this, transaction, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void a(Transaction transaction, TransactionResponse transactionResponse) {
        a((a<T>) transactionResponse, transaction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Type a(Class<?> cls) {
        if (cls.getGenericSuperclass() instanceof ParameterizedType) {
            int i10 = 0;
            return (Type) Optional.ofNullable((ParameterizedType) cls.getGenericSuperclass()).map(new Ag.a(2)).filter(new j(i10)).map(new k(i10)).orElse(null);
        }
        return (Type) Optional.ofNullable(cls.getSuperclass()).map(new l(this, 0)).orElse(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(Type[] typeArr) {
        return typeArr.length > 0;
    }
}
