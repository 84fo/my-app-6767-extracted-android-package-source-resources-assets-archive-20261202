package p469u4;

import com.github.luben.zstd.BuildConfig;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u4.e */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B%\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m29992d2 = {"Lu4/e;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lu4/i;", "topics", "Lu4/a;", "encryptedTopics", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "(Ljava/util/List;)V", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "getEncryptedTopics", "ads-adservices_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C11635e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<C11639i> topics;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<C11631a> EncryptedTopics;

    public C11635e(@NotNull List<C11639i> topics, @NotNull List<C11631a> encryptedTopics) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        Intrinsics.checkNotNullParameter(encryptedTopics, "encryptedTopics");
        this.topics = topics;
        this.EncryptedTopics = encryptedTopics;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<C11639i> m45135a() {
        return this.topics;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C11635e)) {
            return false;
        }
        C11635e c11635e = (C11635e) other;
        return this.topics.size() == c11635e.topics.size() && this.EncryptedTopics.size() == c11635e.EncryptedTopics.size() && Intrinsics.m30301c(new HashSet(this.topics), new HashSet(c11635e.topics)) && Intrinsics.m30301c(new HashSet(this.EncryptedTopics), new HashSet(c11635e.EncryptedTopics));
    }

    public int hashCode() {
        return Objects.hash(this.topics, this.EncryptedTopics);
    }

    @NotNull
    public String toString() {
        return "GetTopicsResponse: Topics=" + this.topics + ", EncryptedTopics=" + this.EncryptedTopics;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C11635e(@NotNull List<C11639i> topics) {
        this(topics, C7220p.m30215k());
        Intrinsics.checkNotNullParameter(topics, "topics");
    }
}
