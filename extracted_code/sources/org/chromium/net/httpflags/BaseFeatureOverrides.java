package org.chromium.net.httpflags;

import com.google.protobuf.AbstractC2663k;
import com.google.protobuf.AbstractC2671o;
import com.google.protobuf.C2656g0;
import com.google.protobuf.C2658h0;
import com.google.protobuf.C2688x;
import com.google.protobuf.E;
import com.google.protobuf.F;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC2668m0;
import com.google.protobuf.InterfaceC2670n0;
import com.google.protobuf.InterfaceC2681t0;
import com.google.protobuf.J;
import com.google.protobuf.V0;
import com.google.protobuf.W;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes4.dex */
public final class BaseFeatureOverrides extends J implements BaseFeatureOverridesOrBuilder {
    private static final BaseFeatureOverrides DEFAULT_INSTANCE;
    public static final int FEATURE_STATES_FIELD_NUMBER = 1;
    private static volatile InterfaceC2681t0 PARSER;
    private C2658h0 featureStates_ = C2658h0.f33458b;

    /* renamed from: org.chromium.net.httpflags.BaseFeatureOverrides$1, reason: invalid class name */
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

    public static final class Builder extends E implements BaseFeatureOverridesOrBuilder {
        public /* synthetic */ Builder(int i10) {
            this();
        }

        public Builder clearFeatureStates() {
            copyOnWrite();
            ((BaseFeatureOverrides) this.instance).getMutableFeatureStatesMap().clear();
            return this;
        }

        @Override // org.chromium.net.httpflags.BaseFeatureOverridesOrBuilder
        public boolean containsFeatureStates(String str) {
            str.getClass();
            return ((BaseFeatureOverrides) this.instance).getFeatureStatesMap().containsKey(str);
        }

        @Override // org.chromium.net.httpflags.BaseFeatureOverridesOrBuilder
        @Deprecated
        public Map<String, FeatureState> getFeatureStates() {
            return getFeatureStatesMap();
        }

        @Override // org.chromium.net.httpflags.BaseFeatureOverridesOrBuilder
        public int getFeatureStatesCount() {
            return ((BaseFeatureOverrides) this.instance).getFeatureStatesMap().size();
        }

        @Override // org.chromium.net.httpflags.BaseFeatureOverridesOrBuilder
        public Map<String, FeatureState> getFeatureStatesMap() {
            return Collections.unmodifiableMap(((BaseFeatureOverrides) this.instance).getFeatureStatesMap());
        }

        @Override // org.chromium.net.httpflags.BaseFeatureOverridesOrBuilder
        public FeatureState getFeatureStatesOrDefault(String str, FeatureState featureState) {
            str.getClass();
            Map<String, FeatureState> featureStatesMap = ((BaseFeatureOverrides) this.instance).getFeatureStatesMap();
            return featureStatesMap.containsKey(str) ? featureStatesMap.get(str) : featureState;
        }

        @Override // org.chromium.net.httpflags.BaseFeatureOverridesOrBuilder
        public FeatureState getFeatureStatesOrThrow(String str) {
            str.getClass();
            Map<String, FeatureState> featureStatesMap = ((BaseFeatureOverrides) this.instance).getFeatureStatesMap();
            if (featureStatesMap.containsKey(str)) {
                return featureStatesMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        public Builder putAllFeatureStates(Map<String, FeatureState> map) {
            copyOnWrite();
            ((BaseFeatureOverrides) this.instance).getMutableFeatureStatesMap().putAll(map);
            return this;
        }

        public Builder putFeatureStates(String str, FeatureState featureState) {
            str.getClass();
            featureState.getClass();
            copyOnWrite();
            ((BaseFeatureOverrides) this.instance).getMutableFeatureStatesMap().put(str, featureState);
            return this;
        }

        public Builder removeFeatureStates(String str) {
            str.getClass();
            copyOnWrite();
            ((BaseFeatureOverrides) this.instance).getMutableFeatureStatesMap().remove(str);
            return this;
        }

        private Builder() {
            super(BaseFeatureOverrides.DEFAULT_INSTANCE);
        }
    }

    public static final class FeatureState extends J implements FeatureStateOrBuilder {
        private static final FeatureState DEFAULT_INSTANCE;
        public static final int ENABLED_FIELD_NUMBER = 1;
        public static final int PARAMS_FIELD_NUMBER = 2;
        private static volatile InterfaceC2681t0 PARSER;
        private int bitField0_;
        private boolean enabled_;
        private C2658h0 params_ = C2658h0.f33458b;

        public static final class Builder extends E implements FeatureStateOrBuilder {
            public /* synthetic */ Builder(int i10) {
                this();
            }

            public Builder clearEnabled() {
                copyOnWrite();
                ((FeatureState) this.instance).clearEnabled();
                return this;
            }

            public Builder clearParams() {
                copyOnWrite();
                ((FeatureState) this.instance).getMutableParamsMap().clear();
                return this;
            }

            @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
            public boolean containsParams(String str) {
                str.getClass();
                return ((FeatureState) this.instance).getParamsMap().containsKey(str);
            }

            @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
            public boolean getEnabled() {
                return ((FeatureState) this.instance).getEnabled();
            }

            @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
            @Deprecated
            public Map<String, AbstractC2663k> getParams() {
                return getParamsMap();
            }

            @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
            public int getParamsCount() {
                return ((FeatureState) this.instance).getParamsMap().size();
            }

            @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
            public Map<String, AbstractC2663k> getParamsMap() {
                return Collections.unmodifiableMap(((FeatureState) this.instance).getParamsMap());
            }

            @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
            public AbstractC2663k getParamsOrDefault(String str, AbstractC2663k abstractC2663k) {
                str.getClass();
                Map<String, AbstractC2663k> paramsMap = ((FeatureState) this.instance).getParamsMap();
                return paramsMap.containsKey(str) ? paramsMap.get(str) : abstractC2663k;
            }

            @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
            public AbstractC2663k getParamsOrThrow(String str) {
                str.getClass();
                Map<String, AbstractC2663k> paramsMap = ((FeatureState) this.instance).getParamsMap();
                if (paramsMap.containsKey(str)) {
                    return paramsMap.get(str);
                }
                throw new IllegalArgumentException();
            }

            @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
            public boolean hasEnabled() {
                return ((FeatureState) this.instance).hasEnabled();
            }

            public Builder putAllParams(Map<String, AbstractC2663k> map) {
                copyOnWrite();
                ((FeatureState) this.instance).getMutableParamsMap().putAll(map);
                return this;
            }

            public Builder putParams(String str, AbstractC2663k abstractC2663k) {
                str.getClass();
                abstractC2663k.getClass();
                copyOnWrite();
                ((FeatureState) this.instance).getMutableParamsMap().put(str, abstractC2663k);
                return this;
            }

            public Builder removeParams(String str) {
                str.getClass();
                copyOnWrite();
                ((FeatureState) this.instance).getMutableParamsMap().remove(str);
                return this;
            }

            public Builder setEnabled(boolean z5) {
                copyOnWrite();
                ((FeatureState) this.instance).setEnabled(z5);
                return this;
            }

            private Builder() {
                super(FeatureState.DEFAULT_INSTANCE);
            }
        }

        public static final class ParamsDefaultEntryHolder {
            static final C2656g0 defaultEntry = new C2656g0(V0.f33408c, V0.f33411f, AbstractC2663k.f33463b);

            private ParamsDefaultEntryHolder() {
            }
        }

        static {
            FeatureState featureState = new FeatureState();
            DEFAULT_INSTANCE = featureState;
            J.registerDefaultInstance(FeatureState.class, featureState);
        }

        private FeatureState() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEnabled() {
            this.bitField0_ &= -2;
            this.enabled_ = false;
        }

        public static FeatureState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, AbstractC2663k> getMutableParamsMap() {
            return internalGetMutableParams();
        }

        private C2658h0 internalGetMutableParams() {
            C2658h0 c2658h0 = this.params_;
            if (!c2658h0.f33459a) {
                this.params_ = c2658h0.c();
            }
            return this.params_;
        }

        private C2658h0 internalGetParams() {
            return this.params_;
        }

        public static Builder newBuilder() {
            return (Builder) DEFAULT_INSTANCE.createBuilder();
        }

        public static FeatureState parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (FeatureState) J.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FeatureState parseFrom(ByteBuffer byteBuffer) throws W {
            return (FeatureState) J.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static InterfaceC2681t0 parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEnabled(boolean z5) {
            this.bitField0_ |= 1;
            this.enabled_ = z5;
        }

        @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
        public boolean containsParams(String str) {
            str.getClass();
            return internalGetParams().containsKey(str);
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
                    return J.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u0001ဇ\u0000\u00022", new Object[]{"bitField0_", "enabled_", "params_", ParamsDefaultEntryHolder.defaultEntry});
                case 3:
                    return new FeatureState();
                case 4:
                    return new Builder(0);
                case 5:
                    return DEFAULT_INSTANCE;
                case 6:
                    InterfaceC2681t0 interfaceC2681t02 = PARSER;
                    if (interfaceC2681t02 != null) {
                        return interfaceC2681t02;
                    }
                    synchronized (FeatureState.class) {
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

        @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
        public boolean getEnabled() {
            return this.enabled_;
        }

        @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
        @Deprecated
        public Map<String, AbstractC2663k> getParams() {
            return getParamsMap();
        }

        @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
        public int getParamsCount() {
            return internalGetParams().size();
        }

        @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
        public Map<String, AbstractC2663k> getParamsMap() {
            return Collections.unmodifiableMap(internalGetParams());
        }

        @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
        public AbstractC2663k getParamsOrDefault(String str, AbstractC2663k abstractC2663k) {
            str.getClass();
            C2658h0 internalGetParams = internalGetParams();
            return internalGetParams.containsKey(str) ? (AbstractC2663k) internalGetParams.get(str) : abstractC2663k;
        }

        @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
        public AbstractC2663k getParamsOrThrow(String str) {
            str.getClass();
            C2658h0 internalGetParams = internalGetParams();
            if (internalGetParams.containsKey(str)) {
                return (AbstractC2663k) internalGetParams.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // org.chromium.net.httpflags.BaseFeatureOverrides.FeatureStateOrBuilder
        public boolean hasEnabled() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(FeatureState featureState) {
            return (Builder) DEFAULT_INSTANCE.createBuilder(featureState);
        }

        public static FeatureState parseDelimitedFrom(InputStream inputStream, C2688x c2688x) throws IOException {
            return (FeatureState) J.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, c2688x);
        }

        public static FeatureState parseFrom(ByteBuffer byteBuffer, C2688x c2688x) throws W {
            return (FeatureState) J.parseFrom(DEFAULT_INSTANCE, byteBuffer, c2688x);
        }

        public static FeatureState parseFrom(AbstractC2663k abstractC2663k) throws W {
            return (FeatureState) J.parseFrom(DEFAULT_INSTANCE, abstractC2663k);
        }

        public static FeatureState parseFrom(AbstractC2663k abstractC2663k, C2688x c2688x) throws W {
            return (FeatureState) J.parseFrom(DEFAULT_INSTANCE, abstractC2663k, c2688x);
        }

        public static FeatureState parseFrom(byte[] bArr) throws W {
            return (FeatureState) J.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static FeatureState parseFrom(byte[] bArr, C2688x c2688x) throws W {
            return (FeatureState) J.parseFrom(DEFAULT_INSTANCE, bArr, c2688x);
        }

        public static FeatureState parseFrom(InputStream inputStream) throws IOException {
            return (FeatureState) J.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static FeatureState parseFrom(InputStream inputStream, C2688x c2688x) throws IOException {
            return (FeatureState) J.parseFrom(DEFAULT_INSTANCE, inputStream, c2688x);
        }

        public static FeatureState parseFrom(AbstractC2671o abstractC2671o) throws IOException {
            return (FeatureState) J.parseFrom(DEFAULT_INSTANCE, abstractC2671o);
        }

        public static FeatureState parseFrom(AbstractC2671o abstractC2671o, C2688x c2688x) throws IOException {
            return (FeatureState) J.parseFrom(DEFAULT_INSTANCE, abstractC2671o, c2688x);
        }
    }

    public interface FeatureStateOrBuilder extends InterfaceC2670n0 {
        boolean containsParams(String str);

        @Override // com.google.protobuf.InterfaceC2670n0
        /* synthetic */ InterfaceC2668m0 getDefaultInstanceForType();

        boolean getEnabled();

        @Deprecated
        Map<String, AbstractC2663k> getParams();

        int getParamsCount();

        Map<String, AbstractC2663k> getParamsMap();

        AbstractC2663k getParamsOrDefault(String str, AbstractC2663k abstractC2663k);

        AbstractC2663k getParamsOrThrow(String str);

        boolean hasEnabled();

        /* synthetic */ boolean isInitialized();
    }

    public static final class FeatureStatesDefaultEntryHolder {
        static final C2656g0 defaultEntry = new C2656g0(V0.f33408c, V0.f33410e, FeatureState.getDefaultInstance());

        private FeatureStatesDefaultEntryHolder() {
        }
    }

    static {
        BaseFeatureOverrides baseFeatureOverrides = new BaseFeatureOverrides();
        DEFAULT_INSTANCE = baseFeatureOverrides;
        J.registerDefaultInstance(BaseFeatureOverrides.class, baseFeatureOverrides);
    }

    private BaseFeatureOverrides() {
    }

    public static BaseFeatureOverrides getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, FeatureState> getMutableFeatureStatesMap() {
        return internalGetMutableFeatureStates();
    }

    private C2658h0 internalGetFeatureStates() {
        return this.featureStates_;
    }

    private C2658h0 internalGetMutableFeatureStates() {
        C2658h0 c2658h0 = this.featureStates_;
        if (!c2658h0.f33459a) {
            this.featureStates_ = c2658h0.c();
        }
        return this.featureStates_;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    public static BaseFeatureOverrides parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BaseFeatureOverrides) J.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BaseFeatureOverrides parseFrom(ByteBuffer byteBuffer) throws W {
        return (BaseFeatureOverrides) J.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static InterfaceC2681t0 parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // org.chromium.net.httpflags.BaseFeatureOverridesOrBuilder
    public boolean containsFeatureStates(String str) {
        str.getClass();
        return internalGetFeatureStates().containsKey(str);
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
                return J.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"featureStates_", FeatureStatesDefaultEntryHolder.defaultEntry});
            case 3:
                return new BaseFeatureOverrides();
            case 4:
                return new Builder(0);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC2681t0 interfaceC2681t02 = PARSER;
                if (interfaceC2681t02 != null) {
                    return interfaceC2681t02;
                }
                synchronized (BaseFeatureOverrides.class) {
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

    @Override // org.chromium.net.httpflags.BaseFeatureOverridesOrBuilder
    @Deprecated
    public Map<String, FeatureState> getFeatureStates() {
        return getFeatureStatesMap();
    }

    @Override // org.chromium.net.httpflags.BaseFeatureOverridesOrBuilder
    public int getFeatureStatesCount() {
        return internalGetFeatureStates().size();
    }

    @Override // org.chromium.net.httpflags.BaseFeatureOverridesOrBuilder
    public Map<String, FeatureState> getFeatureStatesMap() {
        return Collections.unmodifiableMap(internalGetFeatureStates());
    }

    @Override // org.chromium.net.httpflags.BaseFeatureOverridesOrBuilder
    public FeatureState getFeatureStatesOrDefault(String str, FeatureState featureState) {
        str.getClass();
        C2658h0 internalGetFeatureStates = internalGetFeatureStates();
        return internalGetFeatureStates.containsKey(str) ? (FeatureState) internalGetFeatureStates.get(str) : featureState;
    }

    @Override // org.chromium.net.httpflags.BaseFeatureOverridesOrBuilder
    public FeatureState getFeatureStatesOrThrow(String str) {
        str.getClass();
        C2658h0 internalGetFeatureStates = internalGetFeatureStates();
        if (internalGetFeatureStates.containsKey(str)) {
            return (FeatureState) internalGetFeatureStates.get(str);
        }
        throw new IllegalArgumentException();
    }

    public static Builder newBuilder(BaseFeatureOverrides baseFeatureOverrides) {
        return (Builder) DEFAULT_INSTANCE.createBuilder(baseFeatureOverrides);
    }

    public static BaseFeatureOverrides parseDelimitedFrom(InputStream inputStream, C2688x c2688x) throws IOException {
        return (BaseFeatureOverrides) J.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, c2688x);
    }

    public static BaseFeatureOverrides parseFrom(ByteBuffer byteBuffer, C2688x c2688x) throws W {
        return (BaseFeatureOverrides) J.parseFrom(DEFAULT_INSTANCE, byteBuffer, c2688x);
    }

    public static BaseFeatureOverrides parseFrom(AbstractC2663k abstractC2663k) throws W {
        return (BaseFeatureOverrides) J.parseFrom(DEFAULT_INSTANCE, abstractC2663k);
    }

    public static BaseFeatureOverrides parseFrom(AbstractC2663k abstractC2663k, C2688x c2688x) throws W {
        return (BaseFeatureOverrides) J.parseFrom(DEFAULT_INSTANCE, abstractC2663k, c2688x);
    }

    public static BaseFeatureOverrides parseFrom(byte[] bArr) throws W {
        return (BaseFeatureOverrides) J.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static BaseFeatureOverrides parseFrom(byte[] bArr, C2688x c2688x) throws W {
        return (BaseFeatureOverrides) J.parseFrom(DEFAULT_INSTANCE, bArr, c2688x);
    }

    public static BaseFeatureOverrides parseFrom(InputStream inputStream) throws IOException {
        return (BaseFeatureOverrides) J.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static BaseFeatureOverrides parseFrom(InputStream inputStream, C2688x c2688x) throws IOException {
        return (BaseFeatureOverrides) J.parseFrom(DEFAULT_INSTANCE, inputStream, c2688x);
    }

    public static BaseFeatureOverrides parseFrom(AbstractC2671o abstractC2671o) throws IOException {
        return (BaseFeatureOverrides) J.parseFrom(DEFAULT_INSTANCE, abstractC2671o);
    }

    public static BaseFeatureOverrides parseFrom(AbstractC2671o abstractC2671o, C2688x c2688x) throws IOException {
        return (BaseFeatureOverrides) J.parseFrom(DEFAULT_INSTANCE, abstractC2671o, c2688x);
    }
}
