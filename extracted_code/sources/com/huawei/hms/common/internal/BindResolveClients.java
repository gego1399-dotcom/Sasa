package com.huawei.hms.common.internal;

import java.util.ArrayList;
import java.util.ListIterator;

/* loaded from: classes4.dex */
public class BindResolveClients {

    /* renamed from: b, reason: collision with root package name */
    private static final Object f33822b = new Object();

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<ResolveClientBean> f33823a;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final BindResolveClients f33824a = new BindResolveClients();
    }

    public static BindResolveClients getInstance() {
        return b.f33824a;
    }

    public boolean isClientRegistered(ResolveClientBean resolveClientBean) {
        boolean contains;
        synchronized (f33822b) {
            contains = this.f33823a.contains(resolveClientBean);
        }
        return contains;
    }

    public void notifyClientReconnect() {
        synchronized (f33822b) {
            try {
                ListIterator<ResolveClientBean> listIterator = this.f33823a.listIterator();
                while (listIterator.hasNext()) {
                    listIterator.next().clientReconnect();
                }
                this.f33823a.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void register(ResolveClientBean resolveClientBean) {
        if (resolveClientBean == null) {
            return;
        }
        synchronized (f33822b) {
            try {
                if (!this.f33823a.contains(resolveClientBean)) {
                    this.f33823a.add(resolveClientBean);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void unRegister(ResolveClientBean resolveClientBean) {
        if (resolveClientBean == null) {
            return;
        }
        synchronized (f33822b) {
            try {
                if (this.f33823a.contains(resolveClientBean)) {
                    ListIterator<ResolveClientBean> listIterator = this.f33823a.listIterator();
                    while (true) {
                        if (!listIterator.hasNext()) {
                            break;
                        } else if (resolveClientBean.equals(listIterator.next())) {
                            listIterator.remove();
                            break;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void unRegisterAll() {
        synchronized (f33822b) {
            this.f33823a.clear();
        }
    }

    private BindResolveClients() {
        this.f33823a = new ArrayList<>();
    }
}
