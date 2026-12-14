package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.HandlerExecutor;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class ListenerHolder<L> {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f28829a;

    /* renamed from: b, reason: collision with root package name */
    public volatile ListenerKey f28830b;

    public static final class ListenerKey<L> {

        /* renamed from: a, reason: collision with root package name */
        public final Object f28831a;

        /* renamed from: b, reason: collision with root package name */
        public final String f28832b;

        public ListenerKey(L l10, String str) {
            this.f28831a = l10;
            this.f28832b = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ListenerKey)) {
                return false;
            }
            ListenerKey listenerKey = (ListenerKey) obj;
            return this.f28831a == listenerKey.f28831a && this.f28832b.equals(listenerKey.f28832b);
        }

        public int hashCode() {
            return this.f28832b.hashCode() + (System.identityHashCode(this.f28831a) * 31);
        }

        public String toIdString() {
            int identityHashCode = System.identityHashCode(this.f28831a);
            String str = this.f28832b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(identityHashCode).length());
            sb2.append(str);
            sb2.append("@");
            sb2.append(identityHashCode);
            return sb2.toString();
        }
    }

    public interface Notifier<L> {
        void notifyListener(L l10);

        void onNotifyListenerFailed();
    }

    public ListenerHolder(Looper looper, L l10, String str) {
        this.f28829a = new HandlerExecutor(looper);
        this.f28830b = new ListenerKey(Preconditions.checkNotNull(l10, "Listener must not be null"), Preconditions.checkNotEmpty(str));
    }

    public void clear() {
        this.f28830b = null;
    }

    public ListenerKey<L> getListenerKey() {
        return this.f28830b;
    }

    public boolean hasListener() {
        return this.f28830b != null;
    }

    public void notifyListener(Notifier<? super L> notifier) {
        Preconditions.checkNotNull(notifier, "Notifier must not be null");
        this.f28829a.execute(new L(1, this, notifier, false));
    }

    public ListenerHolder(Executor executor, L l10, String str) {
        this.f28829a = (Executor) Preconditions.checkNotNull(executor, "Executor must not be null");
        this.f28830b = new ListenerKey(Preconditions.checkNotNull(l10, "Listener must not be null"), Preconditions.checkNotEmpty(str));
    }
}
