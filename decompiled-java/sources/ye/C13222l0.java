package ye;

import cf.C1602f0;
import cf.EnumC1622p0;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import gf.C5927a;
import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: ye.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C13222l0 implements InterfaceC13230p0 {

    /* JADX INFO: renamed from: a */
    public final String f48455a;

    /* JADX INFO: renamed from: b */
    public final C5927a f48456b;

    /* JADX INFO: renamed from: c */
    public final AbstractC2785h f48457c;

    /* JADX INFO: renamed from: d */
    public final C1602f0.c f48458d;

    /* JADX INFO: renamed from: e */
    public final EnumC1622p0 f48459e;

    /* JADX INFO: renamed from: f */
    public final Integer f48460f;

    public C13222l0(String str, C5927a c5927a, AbstractC2785h abstractC2785h, C1602f0.c cVar, EnumC1622p0 enumC1622p0, Integer num) {
        this.f48455a = str;
        this.f48456b = c5927a;
        this.f48457c = abstractC2785h;
        this.f48458d = cVar;
        this.f48459e = enumC1622p0;
        this.f48460f = num;
    }

    /* JADX INFO: renamed from: b */
    public static C13222l0 m50569b(String str, AbstractC2785h abstractC2785h, C1602f0.c cVar, EnumC1622p0 enumC1622p0, Integer num) throws GeneralSecurityException {
        if (enumC1622p0 == EnumC1622p0.RAW) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        return new C13222l0(str, C13236s0.m50627b(str), abstractC2785h, cVar, enumC1622p0, num);
    }

    @Override // ye.InterfaceC13230p0
    /* JADX INFO: renamed from: a */
    public C5927a mo50570a() {
        return this.f48456b;
    }

    /* JADX INFO: renamed from: c */
    public Integer m50571c() {
        return this.f48460f;
    }

    /* JADX INFO: renamed from: d */
    public C1602f0.c m50572d() {
        return this.f48458d;
    }

    /* JADX INFO: renamed from: e */
    public EnumC1622p0 m50573e() {
        return this.f48459e;
    }

    /* JADX INFO: renamed from: f */
    public String m50574f() {
        return this.f48455a;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC2785h m50575g() {
        return this.f48457c;
    }
}
