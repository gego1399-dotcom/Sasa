package com.deliveryhero.perseus.data.local;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J\"\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0007J\u001e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0013H¦@¢\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u001e\u0010\u001a\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0011J\u001e\u0010\u001b\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\tJ$\u0010\u001c\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH¦@¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010\u0017J\u0016\u0010\u001f\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00028\u0000H¦@¢\u0006\u0002\u0010 J\u001e\u0010!\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\"H¦@¢\u0006\u0002\u0010#J\u001e\u0010$\u001a\u00020\"2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\"H¦@¢\u0006\u0002\u0010#J\u000e\u0010%\u001a\u00028\u0001H¦@¢\u0006\u0002\u0010\u0014¨\u0006&À\u0006\u0003"}, d2 = {"Lcom/deliveryhero/perseus/data/local/LocalStorage;", "K", "T", "", "getString", "", "key", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultValue", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBoolean", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStringSet", "", "getInt", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLong", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putBoolean", AppMeasurementSdk.ConditionalUserProperty.VALUE, "putInt", "putString", "putStringSet", "(Ljava/lang/String;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putLong", "remove", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putFloat", "", "(Ljava/lang/String;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFloat", "clearAll", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface LocalStorage<K, T> {
    Object clearAll(Continuation<? super T> continuation);

    Object getAll(Continuation<? super Map<String, ? extends Object>> continuation);

    Object getBoolean(String str, Continuation<? super Boolean> continuation);

    Object getBoolean(String str, boolean z5, Continuation<? super Boolean> continuation);

    Object getFloat(String str, float f6, Continuation<? super Float> continuation);

    Object getInt(String str, int i10, Continuation<? super Integer> continuation);

    Object getLong(String str, long j10, Continuation<? super Long> continuation);

    Object getString(String str, String str2, Continuation<? super String> continuation);

    Object getString(String str, Continuation<? super String> continuation);

    Object getStringSet(String str, Continuation<? super Set<String>> continuation);

    Object putBoolean(String str, boolean z5, Continuation<? super T> continuation);

    Object putFloat(String str, float f6, Continuation<? super T> continuation);

    Object putInt(String str, int i10, Continuation<? super T> continuation);

    Object putLong(String str, long j10, Continuation<? super T> continuation);

    Object putString(String str, String str2, Continuation<? super T> continuation);

    Object putStringSet(String str, Set<String> set, Continuation<? super T> continuation);

    Object remove(K k10, Continuation<? super T> continuation);
}
