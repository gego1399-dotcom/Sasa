package org.chromium.net.impl.proto;

import com.google.protobuf.AbstractC2647c;
import com.google.protobuf.AbstractC2649d;
import com.google.protobuf.AbstractC2663k;
import com.google.protobuf.AbstractC2671o;
import com.google.protobuf.C2688x;
import com.google.protobuf.E;
import com.google.protobuf.F;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC2681t0;
import com.google.protobuf.J;
import com.google.protobuf.U;
import com.google.protobuf.W;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import org.chromium.net.impl.proto.Proxy;

/* loaded from: classes4.dex */
public final class ProxyOptions extends J implements ProxyOptionsOrBuilder {
    private static final ProxyOptions DEFAULT_INSTANCE;
    private static volatile InterfaceC2681t0 PARSER = null;
    public static final int PROXIES_FIELD_NUMBER = 1;
    private U proxies_ = J.emptyProtobufList();

    /* renamed from: org.chromium.net.impl.proto.ProxyOptions$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[I.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[4] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[5] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[6] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[0] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[1] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class Builder extends E implements ProxyOptionsOrBuilder {
        public /* synthetic */ Builder(int i10) {
            this();
        }

        public Builder addAllProxies(Iterable<? extends Proxy> iterable) {
            copyOnWrite();
            ((ProxyOptions) this.instance).addAllProxies(iterable);
            return this;
        }

        public Builder addProxies(Proxy proxy) {
            copyOnWrite();
            ((ProxyOptions) this.instance).addProxies(proxy);
            return this;
        }

        public Builder clearProxies() {
            copyOnWrite();
            ((ProxyOptions) this.instance).clearProxies();
            return this;
        }

        @Override // org.chromium.net.impl.proto.ProxyOptionsOrBuilder
        public Proxy getProxies(int i10) {
            return ((ProxyOptions) this.instance).getProxies(i10);
        }

        @Override // org.chromium.net.impl.proto.ProxyOptionsOrBuilder
        public int getProxiesCount() {
            return ((ProxyOptions) this.instance).getProxiesCount();
        }

        @Override // org.chromium.net.impl.proto.ProxyOptionsOrBuilder
        public List<Proxy> getProxiesList() {
            return Collections.unmodifiableList(((ProxyOptions) this.instance).getProxiesList());
        }

        public Builder removeProxies(int i10) {
            copyOnWrite();
            ((ProxyOptions) this.instance).removeProxies(i10);
            return this;
        }

        public Builder setProxies(int i10, Proxy proxy) {
            copyOnWrite();
            ((ProxyOptions) this.instance).setProxies(i10, proxy);
            return this;
        }

        private Builder() {
            super(ProxyOptions.DEFAULT_INSTANCE);
        }

        public Builder addProxies(int i10, Proxy proxy) {
            copyOnWrite();
            ((ProxyOptions) this.instance).addProxies(i10, proxy);
            return this;
        }

        public Builder setProxies(int i10, Proxy.Builder builder) {
            copyOnWrite();
            ((ProxyOptions) this.instance).setProxies(i10, (Proxy) builder.m22build());
            return this;
        }

        public Builder addProxies(Proxy.Builder builder) {
            copyOnWrite();
            ((ProxyOptions) this.instance).addProxies((Proxy) builder.m22build());
            return this;
        }

        public Builder addProxies(int i10, Proxy.Builder builder) {
            copyOnWrite();
            ((ProxyOptions) this.instance).addProxies(i10, (Proxy) builder.m22build());
            return this;
        }
    }

    static {
        ProxyOptions proxyOptions = new ProxyOptions();
        DEFAULT_INSTANCE = proxyOptions;
        J.registerDefaultInstance(ProxyOptions.class, proxyOptions);
    }

    private ProxyOptions() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllProxies(Iterable<? extends Proxy> iterable) {
        ensureProxiesIsMutable();
        AbstractC2647c.addAll((Iterable) iterable, (List) this.proxies_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProxies(Proxy proxy) {
        proxy.getClass();
        ensureProxiesIsMutable();
        this.proxies_.add(proxy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProxies() {
        this.proxies_ = J.emptyProtobufList();
    }

    private void ensureProxiesIsMutable() {
        U u = this.proxies_;
        if (((AbstractC2649d) u).f33442a) {
            return;
        }
        this.proxies_ = J.mutableCopy(u);
    }

    public static ProxyOptions getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static ProxyOptions parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ProxyOptions) J.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ProxyOptions parseFrom(ByteBuffer byteBuffer) throws W {
        return (ProxyOptions) J.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static InterfaceC2681t0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeProxies(int i10) {
        ensureProxiesIsMutable();
        this.proxies_.remove(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProxies(int i10, Proxy proxy) {
        proxy.getClass();
        ensureProxiesIsMutable();
        this.proxies_.set(i10, proxy);
    }

    @Override // com.google.protobuf.J
    public final Object dynamicMethod(I i10, Object obj, Object obj2) {
        InterfaceC2681t0 interfaceC2681t0;
        switch (i10.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return J.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"proxies_", Proxy.class});
            case 3:
                return new ProxyOptions();
            case 4:
                return new Builder(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC2681t0 interfaceC2681t02 = PARSER;
                if (interfaceC2681t02 != null) {
                    return interfaceC2681t02;
                }
                synchronized (ProxyOptions.class) {
                    try {
                        interfaceC2681t0 = PARSER;
                        if (interfaceC2681t0 == null) {
                            interfaceC2681t0 = new F();
                            PARSER = interfaceC2681t0;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return interfaceC2681t0;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // org.chromium.net.impl.proto.ProxyOptionsOrBuilder
    public Proxy getProxies(int i10) {
        return (Proxy) this.proxies_.get(i10);
    }

    @Override // org.chromium.net.impl.proto.ProxyOptionsOrBuilder
    public int getProxiesCount() {
        return this.proxies_.size();
    }

    @Override // org.chromium.net.impl.proto.ProxyOptionsOrBuilder
    public List<Proxy> getProxiesList() {
        return this.proxies_;
    }

    public ProxyOrBuilder getProxiesOrBuilder(int i10) {
        return (ProxyOrBuilder) this.proxies_.get(i10);
    }

    public List<? extends ProxyOrBuilder> getProxiesOrBuilderList() {
        return this.proxies_;
    }

    public static Builder newBuilder(ProxyOptions proxyOptions) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(proxyOptions);
    }

    public static ProxyOptions parseDelimitedFrom(InputStream inputStream, C2688x c2688x) throws IOException {
        return (ProxyOptions) J.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, c2688x);
    }

    public static ProxyOptions parseFrom(ByteBuffer byteBuffer, C2688x c2688x) throws W {
        return (ProxyOptions) J.parseFrom(DEFAULT_INSTANCE, byteBuffer, c2688x);
    }

    public static ProxyOptions parseFrom(AbstractC2663k abstractC2663k) throws W {
        return (ProxyOptions) J.parseFrom(DEFAULT_INSTANCE, abstractC2663k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProxies(int i10, Proxy proxy) {
        proxy.getClass();
        ensureProxiesIsMutable();
        this.proxies_.add(i10, proxy);
    }

    public static ProxyOptions parseFrom(AbstractC2663k abstractC2663k, C2688x c2688x) throws W {
        return (ProxyOptions) J.parseFrom(DEFAULT_INSTANCE, abstractC2663k, c2688x);
    }

    public static ProxyOptions parseFrom(byte[] bArr) throws W {
        return (ProxyOptions) J.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static ProxyOptions parseFrom(byte[] bArr, C2688x c2688x) throws W {
        return (ProxyOptions) J.parseFrom(DEFAULT_INSTANCE, bArr, c2688x);
    }

    public static ProxyOptions parseFrom(InputStream inputStream) throws IOException {
        return (ProxyOptions) J.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static ProxyOptions parseFrom(InputStream inputStream, C2688x c2688x) throws IOException {
        return (ProxyOptions) J.parseFrom(DEFAULT_INSTANCE, inputStream, c2688x);
    }

    public static ProxyOptions parseFrom(AbstractC2671o abstractC2671o) throws IOException {
        return (ProxyOptions) J.parseFrom(DEFAULT_INSTANCE, abstractC2671o);
    }

    public static ProxyOptions parseFrom(AbstractC2671o abstractC2671o, C2688x c2688x) throws IOException {
        return (ProxyOptions) J.parseFrom(DEFAULT_INSTANCE, abstractC2671o, c2688x);
    }
}
