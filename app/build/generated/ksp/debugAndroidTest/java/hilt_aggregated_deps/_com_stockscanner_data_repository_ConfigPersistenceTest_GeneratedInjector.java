package hilt_aggregated_deps;

import dagger.hilt.processor.internal.aggregateddeps.AggregatedDeps;
import javax.annotation.processing.Generated;

/**
 * This class should only be referenced by generated code! This class aggregates information across multiple compilations.
 */
@AggregatedDeps(
    components = "dagger.hilt.components.SingletonComponent",
    test = "com.stockscanner.data.repository.ConfigPersistenceTest",
    entryPoints = "com.stockscanner.data.repository.ConfigPersistenceTest_GeneratedInjector"
)
@Generated("dagger.hilt.processor.internal.aggregateddeps.AggregatedDepsGenerator")
public class _com_stockscanner_data_repository_ConfigPersistenceTest_GeneratedInjector {
}
