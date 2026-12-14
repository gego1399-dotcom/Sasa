package com.deliveryhero.adtechsdk.infrastructure.util;

import dl.Y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0012\u0012\u0004\u0012\u00028\u00000\u0002j\b\u0012\u0004\u0012\u00028\u0000`\u0003:\u0001\u001dB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0005J!\u0010\u0018\u001a\u00020\f2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0016¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/deliveryhero/adtechsdk/infrastructure/util/ObservableCollection;", "T", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "<init>", "()V", "Lcom/deliveryhero/adtechsdk/infrastructure/util/ObservableCollection$OnCollectionChangedCallback;", "callback", "Ldl/Y;", "observe", "(Lcom/deliveryhero/adtechsdk/infrastructure/util/ObservableCollection$OnCollectionChangedCallback;)Ldl/Y;", "element", "", "add", "(Ljava/lang/Object;)Z", "remove", "", "index", "removeAt", "(I)Ljava/lang/Object;", "", "clear", "Lkotlin/Function1;", "predicate", "removeAll", "(Lkotlin/jvm/functions/Function1;)Z", "", "observers", "Ljava/util/Set;", "OnCollectionChangedCallback", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ObservableCollection<T> extends ArrayList<T> {
    private final Set<OnCollectionChangedCallback<T>> observers = new LinkedHashSet();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/deliveryhero/adtechsdk/infrastructure/util/ObservableCollection$OnCollectionChangedCallback;", "T", "", "onItemAdded", "", "item", "(Ljava/lang/Object;)V", "onItemRemoved", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnCollectionChangedCallback<T> {
        void onItemAdded(T item);

        void onItemRemoved(T item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observe$lambda$0(ObservableCollection observableCollection, OnCollectionChangedCallback onCollectionChangedCallback) {
        observableCollection.observers.remove(onCollectionChangedCallback);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T element) {
        boolean add = super.add(element);
        if (add) {
            Iterator<T> it = this.observers.iterator();
            while (it.hasNext()) {
                ((OnCollectionChangedCallback) it.next()).onItemAdded(element);
            }
        }
        return add;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        for (T t9 : this) {
            Iterator<T> it = this.observers.iterator();
            while (it.hasNext()) {
                ((OnCollectionChangedCallback) it.next()).onItemRemoved(t9);
            }
        }
        super.clear();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public final Y observe(OnCollectionChangedCallback<T> callback) {
        Intrinsics.d(callback, "callback");
        this.observers.add(callback);
        return new a(0, this, callback);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ T remove(int i10) {
        return removeAt(i10);
    }

    public final boolean removeAll(Function1<? super T, Boolean> predicate) {
        Intrinsics.d(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (T t9 : this) {
            if (predicate.invoke(t9).booleanValue()) {
                arrayList.add(t9);
            }
        }
        Set K02 = CollectionsKt.K0(arrayList);
        boolean removeAll = removeAll(K02);
        if (removeAll) {
            for (T t10 : K02) {
                Iterator<T> it = this.observers.iterator();
                while (it.hasNext()) {
                    ((OnCollectionChangedCallback) it.next()).onItemRemoved(t10);
                }
            }
        }
        return removeAll;
    }

    public T removeAt(int index) {
        T t9 = (T) super.remove(index);
        Iterator<T> it = this.observers.iterator();
        while (it.hasNext()) {
            ((OnCollectionChangedCallback) it.next()).onItemRemoved(t9);
        }
        return t9;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        boolean remove = super.remove(element);
        if (remove) {
            Iterator<T> it = this.observers.iterator();
            while (it.hasNext()) {
                ((OnCollectionChangedCallback) it.next()).onItemRemoved(element);
            }
        }
        return remove;
    }
}
