package com.huawei.hms.hatool;

import java.util.Map;

/* loaded from: classes4.dex */
public class s0 {

    /* renamed from: a, reason: collision with root package name */
    private boolean f34338a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f34339b;

    /* renamed from: c, reason: collision with root package name */
    private String f34340c;

    /* renamed from: d, reason: collision with root package name */
    private String f34341d;

    /* renamed from: e, reason: collision with root package name */
    private String f34342e;

    /* renamed from: f, reason: collision with root package name */
    private String f34343f;

    /* renamed from: g, reason: collision with root package name */
    private j0 f34344g;

    /* renamed from: h, reason: collision with root package name */
    private String f34345h;

    /* renamed from: i, reason: collision with root package name */
    private Map<String, String> f34346i;

    /* renamed from: j, reason: collision with root package name */
    private String f34347j;

    /* renamed from: k, reason: collision with root package name */
    private int f34348k;

    /* renamed from: l, reason: collision with root package name */
    private int f34349l;
    private boolean m;
    private boolean n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f34350o;

    /* renamed from: p, reason: collision with root package name */
    private String f34351p;

    /* renamed from: q, reason: collision with root package name */
    private long f34352q;

    public s0() {
        this.f34342e = "";
        this.f34343f = "";
        this.f34344g = new j0();
        this.f34345h = "";
        this.f34347j = "";
        this.f34348k = 10;
        this.f34349l = 7;
        this.m = true;
        this.n = true;
        this.f34350o = false;
        this.f34352q = 0L;
    }

    public void a(int i10) {
        this.f34348k = i10;
    }

    public int b() {
        return this.f34348k;
    }

    public void c(String str) {
        this.f34351p = str;
    }

    public int d() {
        return this.f34349l;
    }

    public void e(String str) {
        this.f34342e = str;
    }

    public String f() {
        return this.f34340c;
    }

    public void g(String str) {
        this.f34343f = str;
    }

    public String h() {
        return this.f34341d;
    }

    public boolean i() {
        return this.f34350o;
    }

    public j0 j() {
        return this.f34344g;
    }

    public Map<String, String> k() {
        return this.f34346i;
    }

    public long l() {
        return this.f34352q;
    }

    public String m() {
        return this.f34351p;
    }

    public String n() {
        return this.f34345h;
    }

    public String o() {
        return this.f34342e;
    }

    public String p() {
        return this.f34347j;
    }

    public String q() {
        return this.f34343f;
    }

    public s0(s0 s0Var) {
        this.f34342e = "";
        this.f34343f = "";
        this.f34344g = new j0();
        this.f34345h = "";
        this.f34347j = "";
        this.f34348k = 10;
        this.f34349l = 7;
        this.m = true;
        this.n = true;
        this.f34350o = false;
        this.f34352q = 0L;
        this.f34344g = s0Var.f34344g;
        b(s0Var.f34338a);
        a(s0Var.f34340c);
        b(s0Var.f34341d);
        e(s0Var.f34342e);
        g(s0Var.f34343f);
        d(s0Var.f34345h);
        f(s0Var.f34347j);
        c(s0Var.f34339b);
        a(s0Var.f34348k);
        b(s0Var.f34349l);
        d(s0Var.m);
        a(s0Var.n);
        e(s0Var.f34350o);
        a(s0Var.f34346i);
        c(s0Var.f34351p);
        a(s0Var.f34352q);
    }

    public void a(long j10) {
        this.f34352q = j10;
    }

    public void b(int i10) {
        this.f34349l = i10;
    }

    public void c(boolean z5) {
        this.f34339b = z5;
    }

    public void d(String str) {
        this.f34345h = str;
    }

    public void e(boolean z5) {
        this.f34350o = z5;
    }

    public void f(String str) {
        this.f34347j = str;
    }

    public boolean g() {
        return this.m;
    }

    public void a(String str) {
        this.f34340c = str;
    }

    public void b(String str) {
        this.f34341d = str;
    }

    public boolean c() {
        return this.f34338a;
    }

    public void d(boolean z5) {
        this.m = z5;
    }

    public boolean e() {
        return this.f34339b;
    }

    public void a(Map<String, String> map) {
        this.f34346i = map;
    }

    public void b(boolean z5) {
        this.f34338a = z5;
    }

    public void a(boolean z5) {
        this.n = z5;
    }

    public boolean a() {
        return this.n;
    }
}
