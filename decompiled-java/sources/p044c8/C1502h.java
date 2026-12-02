package p044c8;

import androidx.annotation.NonNull;
import java.util.Arrays;
import p615z7.C13745c;

/* JADX INFO: renamed from: c8.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1502h {

    /* JADX INFO: renamed from: a */
    public final C13745c f6382a;

    /* JADX INFO: renamed from: b */
    public final byte[] f6383b;

    public C1502h(@NonNull C13745c c13745c, @NonNull byte[] bArr) {
        if (c13745c == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f6382a = c13745c;
        this.f6383b = bArr;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m8199a() {
        return this.f6383b;
    }

    /* JADX INFO: renamed from: b */
    public C13745c m8200b() {
        return this.f6382a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1502h)) {
            return false;
        }
        C1502h c1502h = (C1502h) obj;
        if (this.f6382a.equals(c1502h.f6382a)) {
            return Arrays.equals(this.f6383b, c1502h.f6383b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f6382a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f6383b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f6382a + ", bytes=[...]}";
    }
}
