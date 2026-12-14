package com.shakebugs.shake.internal;

import android.app.Application;
import com.shakebugs.shake.ShakeGlobalReportConfiguration;
import com.shakebugs.shake.ShakeInfo;
import com.shakebugs.shake.chat.UnreadChatMessagesListener;

/* renamed from: com.shakebugs.shake.internal.t0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC2792t0 {

    /* renamed from: a, reason: collision with root package name */
    private static Application f41113a = null;

    /* renamed from: b, reason: collision with root package name */
    private static ShakeInfo f41114b = null;

    /* renamed from: c, reason: collision with root package name */
    private static String f41115c = null;

    /* renamed from: d, reason: collision with root package name */
    private static String f41116d = null;

    /* renamed from: e, reason: collision with root package name */
    private static boolean f41117e = false;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f41118f = false;

    /* renamed from: g, reason: collision with root package name */
    private static boolean f41119g = false;

    /* renamed from: h, reason: collision with root package name */
    private static boolean f41120h = false;

    /* renamed from: i, reason: collision with root package name */
    private static String f41121i = null;

    /* renamed from: j, reason: collision with root package name */
    private static boolean f41122j = false;

    /* renamed from: k, reason: collision with root package name */
    private static boolean f41123k = false;

    /* renamed from: l, reason: collision with root package name */
    private static boolean f41124l = false;
    private static boolean m = true;
    private static boolean n = false;

    /* renamed from: o, reason: collision with root package name */
    private static boolean f41125o = false;

    /* renamed from: p, reason: collision with root package name */
    private static UnreadChatMessagesListener f41126p;

    /* renamed from: q, reason: collision with root package name */
    private static final ShakeGlobalReportConfiguration f41127q = new W1();

    public static void a(ShakeInfo shakeInfo) {
        f41114b = shakeInfo;
    }

    public static void b(String str) {
        f41116d = str;
    }

    public static String c() {
        return f41116d;
    }

    public static void d(boolean z5) {
        f41117e = z5;
    }

    public static ShakeGlobalReportConfiguration e() {
        return f41127q;
    }

    public static ShakeInfo f() {
        return f41114b;
    }

    public static void g(boolean z5) {
        f41119g = z5;
    }

    public static void h(boolean z5) {
        f41120h = z5;
    }

    public static boolean i() {
        return f41117e;
    }

    public static void j(boolean z5) {
        m = z5;
        f41127q.onGlobalConfigurationChanged();
    }

    public static boolean k() {
        return n;
    }

    public static boolean l() {
        return f41118f;
    }

    public static boolean m() {
        return f41122j;
    }

    public static boolean n() {
        return f41123k;
    }

    public static boolean o() {
        return f41119g;
    }

    public static boolean p() {
        return m;
    }

    public static boolean q() {
        return f41120h;
    }

    public static String a() {
        return f41115c;
    }

    public static Application b() {
        return f41113a;
    }

    public static void c(boolean z5) {
        f41118f = z5;
    }

    public static String d() {
        return f41121i;
    }

    public static void e(boolean z5) {
        f41122j = z5;
    }

    public static void f(boolean z5) {
        f41123k = z5;
    }

    public static boolean g() {
        return f41124l;
    }

    public static UnreadChatMessagesListener h() {
        return f41126p;
    }

    public static void i(boolean z5) {
        f41124l = z5;
    }

    public static void a(String str) {
        f41115c = str;
    }

    public static void b(boolean z5) {
        n = z5;
    }

    public static void c(String str) {
        f41121i = str;
    }

    public static boolean j() {
        return f41125o;
    }

    public static void a(Application application) {
        f41113a = application;
    }

    public static void b(UnreadChatMessagesListener unreadChatMessagesListener) {
        f41126p = unreadChatMessagesListener;
        a(unreadChatMessagesListener);
    }

    public static void a(boolean z5) {
        f41125o = z5;
    }

    private static void a(UnreadChatMessagesListener unreadChatMessagesListener) {
        y3 p10 = t7.p();
        if (p10 == null || unreadChatMessagesListener == null) {
            return;
        }
        unreadChatMessagesListener.onUnreadMessagesCountChanged(p10.b());
    }
}
