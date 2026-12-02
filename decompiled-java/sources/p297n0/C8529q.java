package p297n0;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import p144g0.C5526k0;

/* JADX INFO: renamed from: n0.q */
/* JADX INFO: loaded from: classes.dex */
public final class C8529q extends C8523o3.f {

    /* JADX INFO: renamed from: a */
    public final AbstractC8551u1 f32597a;

    /* JADX INFO: renamed from: b */
    public final List<AbstractC8551u1> f32598b;

    /* JADX INFO: renamed from: c */
    public final String f32599c;

    /* JADX INFO: renamed from: d */
    public final int f32600d;

    /* JADX INFO: renamed from: e */
    public final int f32601e;

    /* JADX INFO: renamed from: f */
    public final C5526k0 f32602f;

    /* JADX INFO: renamed from: n0.q$b */
    public static final class b extends C8523o3.f.a {

        /* JADX INFO: renamed from: a */
        public AbstractC8551u1 f32603a;

        /* JADX INFO: renamed from: b */
        public List<AbstractC8551u1> f32604b;

        /* JADX INFO: renamed from: c */
        public String f32605c;

        /* JADX INFO: renamed from: d */
        public Integer f32606d;

        /* JADX INFO: renamed from: e */
        public Integer f32607e;

        /* JADX INFO: renamed from: f */
        public C5526k0 f32608f;

        @Override // p297n0.C8523o3.f.a
        /* JADX INFO: renamed from: a */
        public C8523o3.f mo35064a() {
            AbstractC8551u1 abstractC8551u1 = this.f32603a;
            String str = BuildConfig.FLAVOR;
            if (abstractC8551u1 == null) {
                str = BuildConfig.FLAVOR + " surface";
            }
            if (this.f32604b == null) {
                str = str + " sharedSurfaces";
            }
            if (this.f32606d == null) {
                str = str + " mirrorMode";
            }
            if (this.f32607e == null) {
                str = str + " surfaceGroupId";
            }
            if (this.f32608f == null) {
                str = str + " dynamicRange";
            }
            if (str.isEmpty()) {
                return new C8529q(this.f32603a, this.f32604b, this.f32605c, this.f32606d.intValue(), this.f32607e.intValue(), this.f32608f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p297n0.C8523o3.f.a
        /* JADX INFO: renamed from: b */
        public C8523o3.f.a mo35065b(C5526k0 c5526k0) {
            if (c5526k0 == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f32608f = c5526k0;
            return this;
        }

        @Override // p297n0.C8523o3.f.a
        /* JADX INFO: renamed from: c */
        public C8523o3.f.a mo35066c(int i10) {
            this.f32606d = Integer.valueOf(i10);
            return this;
        }

        @Override // p297n0.C8523o3.f.a
        /* JADX INFO: renamed from: d */
        public C8523o3.f.a mo35067d(String str) {
            this.f32605c = str;
            return this;
        }

        @Override // p297n0.C8523o3.f.a
        /* JADX INFO: renamed from: e */
        public C8523o3.f.a mo35068e(List<AbstractC8551u1> list) {
            if (list == null) {
                throw new NullPointerException("Null sharedSurfaces");
            }
            this.f32604b = list;
            return this;
        }

        @Override // p297n0.C8523o3.f.a
        /* JADX INFO: renamed from: f */
        public C8523o3.f.a mo35069f(int i10) {
            this.f32607e = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public C8523o3.f.a m35086g(AbstractC8551u1 abstractC8551u1) {
            if (abstractC8551u1 == null) {
                throw new NullPointerException("Null surface");
            }
            this.f32603a = abstractC8551u1;
            return this;
        }
    }

    @Override // p297n0.C8523o3.f
    /* JADX INFO: renamed from: b */
    public C5526k0 mo35058b() {
        return this.f32602f;
    }

    @Override // p297n0.C8523o3.f
    /* JADX INFO: renamed from: c */
    public int mo35059c() {
        return this.f32600d;
    }

    @Override // p297n0.C8523o3.f
    /* JADX INFO: renamed from: d */
    public String mo35060d() {
        return this.f32599c;
    }

    @Override // p297n0.C8523o3.f
    /* JADX INFO: renamed from: e */
    public List<AbstractC8551u1> mo35061e() {
        return this.f32598b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8523o3.f) {
            C8523o3.f fVar = (C8523o3.f) obj;
            if (this.f32597a.equals(fVar.mo35062f()) && this.f32598b.equals(fVar.mo35061e()) && ((str = this.f32599c) != null ? str.equals(fVar.mo35060d()) : fVar.mo35060d() == null) && this.f32600d == fVar.mo35059c() && this.f32601e == fVar.mo35063g() && this.f32602f.equals(fVar.mo35058b())) {
                return true;
            }
        }
        return false;
    }

    @Override // p297n0.C8523o3.f
    /* JADX INFO: renamed from: f */
    public AbstractC8551u1 mo35062f() {
        return this.f32597a;
    }

    @Override // p297n0.C8523o3.f
    /* JADX INFO: renamed from: g */
    public int mo35063g() {
        return this.f32601e;
    }

    public int hashCode() {
        int iHashCode = (((this.f32597a.hashCode() ^ 1000003) * 1000003) ^ this.f32598b.hashCode()) * 1000003;
        String str = this.f32599c;
        return ((((((iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f32600d) * 1000003) ^ this.f32601e) * 1000003) ^ this.f32602f.hashCode();
    }

    public String toString() {
        return "OutputConfig{surface=" + this.f32597a + ", sharedSurfaces=" + this.f32598b + ", physicalCameraId=" + this.f32599c + ", mirrorMode=" + this.f32600d + ", surfaceGroupId=" + this.f32601e + ", dynamicRange=" + this.f32602f + "}";
    }

    public C8529q(AbstractC8551u1 abstractC8551u1, List<AbstractC8551u1> list, String str, int i10, int i11, C5526k0 c5526k0) {
        this.f32597a = abstractC8551u1;
        this.f32598b = list;
        this.f32599c = str;
        this.f32600d = i10;
        this.f32601e = i11;
        this.f32602f = c5526k0;
    }
}
