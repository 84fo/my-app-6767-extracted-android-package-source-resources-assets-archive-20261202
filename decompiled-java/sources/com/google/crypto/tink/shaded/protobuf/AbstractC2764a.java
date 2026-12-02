package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC2764a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2764a.a;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2764a<MessageType extends AbstractC2764a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC2819s0 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a$a */
    public static abstract class a<MessageType extends AbstractC2764a<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements InterfaceC2819s0.a {
        /* JADX INFO: renamed from: p */
        public static C2802m1 m13734p(InterfaceC2819s0 interfaceC2819s0) {
            return new C2802m1(interfaceC2819s0);
        }

        /* JADX INFO: renamed from: l */
        public abstract BuilderType mo8365l(MessageType messagetype);

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public BuilderType mo8363N(InterfaceC2819s0 interfaceC2819s0) {
            if (mo8356f().getClass().isInstance(interfaceC2819s0)) {
                return (BuilderType) mo8365l((AbstractC2764a) interfaceC2819s0);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0
    /* JADX INFO: renamed from: b */
    public AbstractC2785h mo13726b() {
        try {
            AbstractC2785h.h hVarM13915l = AbstractC2785h.m13915l(mo14533c());
            mo14535k(hVarM13915l.m13934b());
            return hVarM13915l.m13933a();
        } catch (IOException e10) {
            throw new RuntimeException(m13729j("ByteString"), e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public int mo13727g() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: h */
    public int mo13728h(InterfaceC2784g1 interfaceC2784g1) {
        int iMo13727g = mo13727g();
        if (iMo13727g != -1) {
            return iMo13727g;
        }
        int iMo13900d = interfaceC2784g1.mo13900d(this);
        mo13731m(iMo13900d);
        return iMo13900d;
    }

    /* JADX INFO: renamed from: j */
    public final String m13729j(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    /* JADX INFO: renamed from: l */
    public C2802m1 m13730l() {
        return new C2802m1(this);
    }

    /* JADX INFO: renamed from: m */
    public void mo13731m(int i10) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: n */
    public byte[] m13732n() {
        try {
            byte[] bArr = new byte[mo14533c()];
            AbstractC2794k abstractC2794kM14144f0 = AbstractC2794k.m14144f0(bArr);
            mo14535k(abstractC2794kM14144f0);
            abstractC2794kM14144f0.m14186c();
            return bArr;
        } catch (IOException e10) {
            throw new RuntimeException(m13729j("byte array"), e10);
        }
    }

    /* JADX INFO: renamed from: o */
    public void m13733o(OutputStream outputStream) {
        AbstractC2794k abstractC2794kM14142e0 = AbstractC2794k.m14142e0(outputStream, AbstractC2794k.m14120I(mo14533c()));
        mo14535k(abstractC2794kM14142e0);
        abstractC2794kM14142e0.mo14185b0();
    }
}
