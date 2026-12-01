DigitalProductTest checks valid price changes, negative prices and discount boundaries, while ProductServiceTest checks product retrieval, saving and deletion, and InMemoryProductRepositoryTest checks repository operations.

The repository is mocked in ProductServiceTest so the service can be tested independently, and a failing test points to a problem in the service rather than the real repository.

The ProductService coverage report shows 94% line coverage, which is above the required 70%; the remaining uncovered lines and other untested application paths are not fully covered by these tests.