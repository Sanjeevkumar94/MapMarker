package com.mapmarker.viewmodel;

import com.mapmarker.data.repository.MarkerRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class MarkerViewModel_Factory implements Factory<MarkerViewModel> {
  private final Provider<MarkerRepository> repositoryProvider;

  public MarkerViewModel_Factory(Provider<MarkerRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public MarkerViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static MarkerViewModel_Factory create(Provider<MarkerRepository> repositoryProvider) {
    return new MarkerViewModel_Factory(repositoryProvider);
  }

  public static MarkerViewModel newInstance(MarkerRepository repository) {
    return new MarkerViewModel(repository);
  }
}
