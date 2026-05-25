package com.mapmarker.di;

import com.mapmarker.data.local.MarkerDao;
import com.mapmarker.data.local.MarkerDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class AppModule_ProvideMarkerDaoFactory implements Factory<MarkerDao> {
  private final Provider<MarkerDatabase> databaseProvider;

  public AppModule_ProvideMarkerDaoFactory(Provider<MarkerDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public MarkerDao get() {
    return provideMarkerDao(databaseProvider.get());
  }

  public static AppModule_ProvideMarkerDaoFactory create(
      Provider<MarkerDatabase> databaseProvider) {
    return new AppModule_ProvideMarkerDaoFactory(databaseProvider);
  }

  public static MarkerDao provideMarkerDao(MarkerDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideMarkerDao(database));
  }
}
