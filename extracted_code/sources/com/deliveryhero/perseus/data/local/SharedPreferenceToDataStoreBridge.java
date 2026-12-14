package com.deliveryhero.perseus.data.local;

import android.content.Context;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import f2.AbstractC3257g;
import f2.C3255e;
import j0.f;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ<\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\u00062\u001c\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J$\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u0096@¢\u0006\u0004\b\u0012\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0017\u0010\u0013J \u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J \u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00192\u0006\u0010\u000b\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u001a\u0010\u0013J \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001e\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001eH\u0096@¢\u0006\u0004\b\u001f\u0010 J \u0010\"\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020!H\u0096@¢\u0006\u0004\b\"\u0010#J \u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020$H\u0096@¢\u0006\u0004\b%\u0010&J \u0010(\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b(\u0010\u0018J \u0010)\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u001bH\u0096@¢\u0006\u0004\b)\u0010\u001dJ \u0010*\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b*\u0010\u0015J&\u0010+\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\u0019H\u0096@¢\u0006\u0004\b+\u0010,J \u0010-\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010'\u001a\u00020!H\u0096@¢\u0006\u0004\b-\u0010#J \u0010.\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010'\u001a\u00020$H\u0096@¢\u0006\u0004\b.\u0010&J\u001c\u0010/\u001a\u00020\u00032\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0096@¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b1\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/deliveryhero/perseus/data/local/SharedPreferenceToDataStoreBridge;", "Lcom/deliveryhero/perseus/data/local/LocalStorage;", "Lf2/e;", "Lf2/g;", "Landroid/content/Context;", "context", "", "storageName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "T", "key", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "getOrPut", "migrate", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getString", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultValue", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getBoolean", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getStringSet", "", "getInt", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getLong", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getFloat", "(Ljava/lang/String;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppMeasurementSdk.ConditionalUserProperty.VALUE, "putBoolean", "putInt", "putString", "putStringSet", "(Ljava/lang/String;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putLong", "putFloat", "remove", "(Lf2/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAll", "Landroid/content/Context;", "Lcom/deliveryhero/perseus/data/local/SharedPreferencesLocalStorage;", "sharedPreference", "Lcom/deliveryhero/perseus/data/local/SharedPreferencesLocalStorage;", "Lcom/deliveryhero/perseus/data/local/UnencryptedSharedPreferencesLocalStorage;", "dataStore", "Lcom/deliveryhero/perseus/data/local/UnencryptedSharedPreferencesLocalStorage;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SharedPreferenceToDataStoreBridge implements LocalStorage<C3255e, AbstractC3257g> {
    private final Context context;
    private final UnencryptedSharedPreferencesLocalStorage dataStore;
    private final SharedPreferencesLocalStorage sharedPreference;

    public SharedPreferenceToDataStoreBridge(Context context, String storageName) {
        Intrinsics.d(context, "context");
        Intrinsics.d(storageName, "storageName");
        this.context = context;
        this.sharedPreference = new SharedPreferencesLocalStorage(context, storageName);
        this.dataStore = new UnencryptedSharedPreferencesLocalStorage(context, storageName, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object migrate(java.lang.String r5, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r6, kotlin.coroutines.Continuation<? super T> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$migrate$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$migrate$1 r0 = (com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$migrate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$migrate$1 r0 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$migrate$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$1
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.a(r7)
            goto L4a
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            kotlin.ResultKt.a(r7)
            r0.L$0 = r5
            r7 = 0
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r7 = r6.invoke(r0)
            if (r7 != r1) goto L4a
            return r1
        L4a:
            com.deliveryhero.perseus.data.local.SharedPreferencesLocalStorage r6 = r4.sharedPreference
            r6.remove(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge.migrate(java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    public Object clearAll(Continuation<? super AbstractC3257g> continuation) {
        this.sharedPreference.clearAll();
        return this.dataStore.clearAll(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getAll(kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ? extends java.lang.Object>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getAll$1
            if (r0 == 0) goto L13
            r0 = r6
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getAll$1 r0 = (com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getAll$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getAll$1 r0 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getAll$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.L$0
            java.util.Map r0 = (java.util.Map) r0
            kotlin.ResultKt.a(r6)
            goto L4e
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L35:
            kotlin.ResultKt.a(r6)
            com.deliveryhero.perseus.data.local.SharedPreferencesLocalStorage r6 = r5.sharedPreference
            java.util.Map r6 = r6.getAll()
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage r2 = r5.dataStore
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r0 = r2.getAll(r0)
            if (r0 != r1) goto L4b
            return r1
        L4b:
            r4 = r0
            r0 = r6
            r6 = r4
        L4e:
            java.util.Map r6 = (java.util.Map) r6
            java.util.LinkedHashMap r6 = kotlin.collections.y.t(r0, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge.getAll(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x004d, code lost:
    
        if (r7 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getBoolean(java.lang.String r6, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$1 r0 = (com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$1 r0 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r7)
            return r7
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r7)
            goto L50
        L40:
            kotlin.ResultKt.a(r7)
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage r7 = r5.dataStore
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.getBooleanOrNull(r6, r0)
            if (r7 != r1) goto L50
            goto L78
        L50:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            if (r7 == 0) goto L5d
            boolean r6 = r7.booleanValue()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L5d:
            com.deliveryhero.perseus.data.local.SharedPreferencesLocalStorage r7 = r5.sharedPreference
            boolean r7 = r7.contains(r6)
            if (r7 != 0) goto L68
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L68:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$3 r7 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$3
            r2 = 0
            r7.<init>(r5, r6, r2)
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r6 = r5.migrate(r6, r7, r0)
            if (r6 != r1) goto L79
        L78:
            return r1
        L79:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge.getBoolean(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        if (r8 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getFloat(java.lang.String r6, float r7, kotlin.coroutines.Continuation<? super java.lang.Float> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getFloat$1
            if (r0 == 0) goto L13
            r0 = r8
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getFloat$1 r0 = (com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getFloat$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getFloat$1 r0 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getFloat$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r8)
            return r8
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            float r7 = r0.F$0
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r8)
            goto L54
        L42:
            kotlin.ResultKt.a(r8)
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage r8 = r5.dataStore
            r0.L$0 = r6
            r0.F$0 = r7
            r0.label = r4
            java.lang.Object r8 = r8.getFloatOrNull(r6, r0)
            if (r8 != r1) goto L54
            goto L82
        L54:
            java.lang.Float r8 = (java.lang.Float) r8
            if (r8 == 0) goto L62
            float r6 = r8.floatValue()
            java.lang.Float r7 = new java.lang.Float
            r7.<init>(r6)
            return r7
        L62:
            com.deliveryhero.perseus.data.local.SharedPreferencesLocalStorage r8 = r5.sharedPreference
            boolean r8 = r8.contains(r6)
            if (r8 != 0) goto L70
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r7)
            return r6
        L70:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getFloat$3 r8 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getFloat$3
            r2 = 0
            r8.<init>(r5, r6, r7, r2)
            r0.L$0 = r2
            r0.F$0 = r7
            r0.label = r3
            java.lang.Object r6 = r5.migrate(r6, r8, r0)
            if (r6 != r1) goto L83
        L82:
            return r1
        L83:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge.getFloat(java.lang.String, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        if (r8 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getInt(java.lang.String r6, int r7, kotlin.coroutines.Continuation<? super java.lang.Integer> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getInt$1
            if (r0 == 0) goto L13
            r0 = r8
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getInt$1 r0 = (com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getInt$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getInt$1 r0 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getInt$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r8)
            return r8
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            int r7 = r0.I$0
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r8)
            goto L54
        L42:
            kotlin.ResultKt.a(r8)
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage r8 = r5.dataStore
            r0.L$0 = r6
            r0.I$0 = r7
            r0.label = r4
            java.lang.Object r8 = r8.getIntOrNull(r6, r0)
            if (r8 != r1) goto L54
            goto L82
        L54:
            java.lang.Integer r8 = (java.lang.Integer) r8
            if (r8 == 0) goto L62
            int r6 = r8.intValue()
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
            return r7
        L62:
            com.deliveryhero.perseus.data.local.SharedPreferencesLocalStorage r8 = r5.sharedPreference
            boolean r8 = r8.contains(r6)
            if (r8 != 0) goto L70
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r7)
            return r6
        L70:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getInt$3 r8 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getInt$3
            r2 = 0
            r8.<init>(r5, r6, r7, r2)
            r0.L$0 = r2
            r0.I$0 = r7
            r0.label = r3
            java.lang.Object r6 = r5.migrate(r6, r8, r0)
            if (r6 != r1) goto L83
        L82:
            return r1
        L83:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge.getInt(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getLong(java.lang.String r11, long r12, kotlin.coroutines.Continuation<? super java.lang.Long> r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getLong$1
            if (r0 == 0) goto L13
            r0 = r14
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getLong$1 r0 = (com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getLong$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getLong$1 r0 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getLong$1
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r11 = r0.L$0
            java.lang.String r11 = (java.lang.String) r11
            kotlin.ResultKt.a(r14)
            return r14
        L30:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L38:
            long r12 = r0.J$0
            java.lang.Object r11 = r0.L$0
            java.lang.String r11 = (java.lang.String) r11
            kotlin.ResultKt.a(r14)
        L41:
            r6 = r11
            r7 = r12
            goto L57
        L44:
            kotlin.ResultKt.a(r14)
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage r14 = r10.dataStore
            r0.L$0 = r11
            r0.J$0 = r12
            r0.label = r4
            java.lang.Object r14 = r14.getLongOrNull(r11, r0)
            if (r14 != r1) goto L41
            r5 = r10
            goto L87
        L57:
            java.lang.Long r14 = (java.lang.Long) r14
            if (r14 == 0) goto L65
            long r11 = r14.longValue()
            java.lang.Long r13 = new java.lang.Long
            r13.<init>(r11)
            return r13
        L65:
            com.deliveryhero.perseus.data.local.SharedPreferencesLocalStorage r11 = r10.sharedPreference
            boolean r11 = r11.contains(r6)
            if (r11 != 0) goto L73
            java.lang.Long r11 = new java.lang.Long
            r11.<init>(r7)
            return r11
        L73:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getLong$3 r4 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getLong$3
            r9 = 0
            r5 = r10
            r4.<init>(r5, r6, r7, r9)
            r11 = 0
            r0.L$0 = r11
            r0.J$0 = r7
            r0.label = r3
            java.lang.Object r11 = r10.migrate(r6, r4, r0)
            if (r11 != r1) goto L88
        L87:
            return r1
        L88:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge.getLong(java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0051, code lost:
    
        if (r7 == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getString(java.lang.String r6, kotlin.coroutines.Continuation<? super java.lang.String> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$1 r0 = (com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$1 r0 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r7)
            return r7
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r7)
            goto L54
        L44:
            kotlin.ResultKt.a(r7)
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage r7 = r5.dataStore
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.getString(r6, r0)
            if (r7 != r1) goto L54
            goto L74
        L54:
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L59
            return r7
        L59:
            com.deliveryhero.perseus.data.local.SharedPreferencesLocalStorage r7 = r5.sharedPreference
            java.lang.String r7 = r7.getString(r6)
            r2 = 0
            if (r7 != 0) goto L63
            return r2
        L63:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$3 r4 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$3
            r4.<init>(r5, r6, r7, r2)
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r6 = r5.migrate(r6, r4, r0)
            if (r6 != r1) goto L75
        L74:
            return r1
        L75:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge.getString(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0051, code lost:
    
        if (r7 == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getStringSet(java.lang.String r6, kotlin.coroutines.Continuation<? super java.util.Set<java.lang.String>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getStringSet$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getStringSet$1 r0 = (com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getStringSet$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getStringSet$1 r0 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getStringSet$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$1
            java.util.Set r6 = (java.util.Set) r6
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r7)
            return r7
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r7)
            goto L54
        L44:
            kotlin.ResultKt.a(r7)
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage r7 = r5.dataStore
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.getStringSet(r6, r0)
            if (r7 != r1) goto L54
            goto L74
        L54:
            java.util.Set r7 = (java.util.Set) r7
            if (r7 == 0) goto L59
            return r7
        L59:
            com.deliveryhero.perseus.data.local.SharedPreferencesLocalStorage r7 = r5.sharedPreference
            java.util.Set r7 = r7.getStringSet(r6)
            r2 = 0
            if (r7 != 0) goto L63
            return r2
        L63:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getStringSet$3 r4 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getStringSet$3
            r4.<init>(r5, r6, r7, r2)
            r0.L$0 = r2
            r0.L$1 = r2
            r0.label = r3
            java.lang.Object r6 = r5.migrate(r6, r4, r0)
            if (r6 != r1) goto L75
        L74:
            return r1
        L75:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge.getStringSet(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    public Object putBoolean(String str, boolean z5, Continuation<? super AbstractC3257g> continuation) {
        return this.dataStore.putBoolean(str, z5, continuation);
    }

    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    public Object putFloat(String str, float f6, Continuation<? super AbstractC3257g> continuation) {
        return this.dataStore.putFloat(str, f6, continuation);
    }

    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    public Object putInt(String str, int i10, Continuation<? super AbstractC3257g> continuation) {
        return this.dataStore.putInt(str, i10, continuation);
    }

    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    public Object putLong(String str, long j10, Continuation<? super AbstractC3257g> continuation) {
        return this.dataStore.putLong(str, j10, continuation);
    }

    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    public Object putString(String str, String str2, Continuation<? super AbstractC3257g> continuation) {
        return this.dataStore.putString(str, str2, continuation);
    }

    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    public Object putStringSet(String str, Set<String> set, Continuation<? super AbstractC3257g> continuation) {
        return this.dataStore.putStringSet(str, set, continuation);
    }

    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    public Object remove(C3255e c3255e, Continuation<? super AbstractC3257g> continuation) {
        this.sharedPreference.remove(c3255e.f44413a);
        return this.dataStore.remove(c3255e, continuation);
    }

    public /* synthetic */ SharedPreferenceToDataStoreBridge(Context context, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? f.h(context.getPackageName(), "_unencrypted_preferences") : str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005c, code lost:
    
        if (r8 == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getString(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation<? super java.lang.String> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$4
            if (r0 == 0) goto L13
            r0 = r8
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$4 r0 = (com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$4) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$4 r0 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$4
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4d
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r6 = r0.L$2
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r8)
            return r8
        L38:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L40:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r8)
            goto L5f
        L4d:
            kotlin.ResultKt.a(r8)
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage r8 = r5.dataStore
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r8.getString(r6, r0)
            if (r8 != r1) goto L5f
            goto L81
        L5f:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L64
            return r8
        L64:
            com.deliveryhero.perseus.data.local.SharedPreferencesLocalStorage r8 = r5.sharedPreference
            java.lang.String r8 = r8.getString(r6)
            if (r8 != 0) goto L6d
            return r7
        L6d:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$6 r7 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getString$6
            r2 = 0
            r7.<init>(r5, r6, r8, r2)
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.label = r3
            java.lang.Object r6 = r5.migrate(r6, r7, r0)
            if (r6 != r1) goto L82
        L81:
            return r1
        L82:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge.getString(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0051, code lost:
    
        if (r8 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.deliveryhero.perseus.data.local.LocalStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getBoolean(java.lang.String r6, boolean r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$4
            if (r0 == 0) goto L13
            r0 = r8
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$4 r0 = (com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$4) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$4 r0 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$4
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r8)
            return r8
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            boolean r7 = r0.Z$0
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.a(r8)
            goto L54
        L42:
            kotlin.ResultKt.a(r8)
            com.deliveryhero.perseus.data.local.UnencryptedSharedPreferencesLocalStorage r8 = r5.dataStore
            r0.L$0 = r6
            r0.Z$0 = r7
            r0.label = r4
            java.lang.Object r8 = r8.getBooleanOrNull(r6, r0)
            if (r8 != r1) goto L54
            goto L80
        L54:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            if (r8 == 0) goto L61
            boolean r6 = r8.booleanValue()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
        L61:
            com.deliveryhero.perseus.data.local.SharedPreferencesLocalStorage r8 = r5.sharedPreference
            boolean r8 = r8.contains(r6)
            if (r8 != 0) goto L6e
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r7)
            return r6
        L6e:
            com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$6 r8 = new com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge$getBoolean$6
            r2 = 0
            r8.<init>(r5, r6, r7, r2)
            r0.L$0 = r2
            r0.Z$0 = r7
            r0.label = r3
            java.lang.Object r6 = r5.migrate(r6, r8, r0)
            if (r6 != r1) goto L81
        L80:
            return r1
        L81:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge.getBoolean(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
