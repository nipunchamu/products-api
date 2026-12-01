Modularity: ProductService.java uses the ProductRepository interface, not the InMemoryProductRepository class.
Testability: I can now test ProductService with a fake repository, because it no longer creates its own list.
Swap test: moving to a database means writing one new repository class, and ProductService.java would not change.