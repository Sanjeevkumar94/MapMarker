package com.mapmarker.data.repository;

import com.mapmarker.data.local.MarkerDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class MarkerRepository_Factory implements Factory<MarkerRepository> {
  private final Provider<MarkerDao> markerDaoProvider;

  public MarkerRepository_Factory(Provider<MarkerDao> markerDaoProvider) {
    this.markerDaoProvider = markerDaoProvider;
  }

  @Override
  public MarkerRepository get() {
    return newInstance(markerDaoProvider.get());
  }

  public static MarkerRepository_Factory create(Provider<MarkerDao> markerDaoProvider) {
    return new MarkerRepository_Factory(markerDaoProvider);
  }

  public static MarkerRepository newInstance(MarkerDao markerDao) {
    return new MarkerRepository(markerDao);
  }
}
