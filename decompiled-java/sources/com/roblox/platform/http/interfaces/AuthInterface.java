package com.roblox.platform.http.interfaces;

import ml.C8108a;
import mv.AbstractC8403i0;
import p177hl.C6212a;
import p177hl.C6213b;
import p177hl.C6214c;
import p445sw.InterfaceC11137d;
import p516vw.InterfaceC12359a;
import p516vw.InterfaceC12373o;

/* JADX INFO: loaded from: classes2.dex */
public interface AuthInterface {
    @InterfaceC12373o("/v1/username")
    InterfaceC11137d<AbstractC8403i0> updateUsername(@InterfaceC12359a C8108a c8108a);

    @InterfaceC12373o("/v2/verified-signup")
    InterfaceC11137d<Object> verifiedSignUp(@InterfaceC12359a C6213b c6213b);

    @InterfaceC12373o("/v2/verified-signup/challenge")
    InterfaceC11137d<Object> verifiedSignUpChallenge(@InterfaceC12359a C6212a c6212a);

    @InterfaceC12373o("/v2/verified-signup/voucher")
    InterfaceC11137d<Object> verifiedSignUpVerify(@InterfaceC12359a C6214c c6214c);
}
